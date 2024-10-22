package ForumSite.util;

import com.jcraft.jsch.*;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/**
 * ClassName:SFTP_SSHUtil
 * Description:
 *
 * @Author:独酌
 * @Create:2024/7/30 8:01
 */
@Component //将SSH连接类交给 SpringBoot管理，当其被摧毁时，关闭连接
public class SFTP_SSHUtil /*implements DisposableBean*/ {

    private static final String BASE_PATH = "/www/wwwroot/123.57.144.143";
    private static final String DATABASE_BASE_PATH = "http://123.57.144.143";
    private static final String USER_NAME = "root";
    private static final String HOST = "123.57.144.143";
//    private static final String HOST = "localhost";
    private static final Integer PORT = 22;
    private static final String PASSWORD = "Oy+ZL/qIUaiwC4RZM7o2rQ==";
    private static ChannelSftp sftp = null;
    private static Session session = null;

    /*static{

        try {
            //创建连接对象
            JSch jsch = new JSch();
            // 建立SSH连接，并指定SSH服务器的IP和端口号和密码
            session = jsch.getSession(USER_NAME, HOST, PORT);
            session.setPassword(EncryptionUtil.decrypt(PASSWORD,"dxfrbynklopdfh)*^$#@!~124567890f"));

            // 关闭主机key检查
            session.setConfig("StrictHostKeyChecking", "no");

            // 建立连接
            session.connect();

            // 打开SFTP通道
            Channel channel = session.openChannel("sftp");
            channel.connect();

            // 获取SFTP通道
            sftp = (ChannelSftp)channel;

            //设置文件名的编码类型（支持中文目录、文件名）
            sftp.setFilenameEncoding("UTF-8");
        } catch (Exception e) {
            System.out.println("连接出错");
        }

    }*/

    /**
     * 进一步封装FTP
     * @param targetPath 文件的储存路径：调用时，相当于进入了连接的 FTP 的根目录，这个 filePath 是指根目录下的子目录
     *                 <example>
     *                 filePath = "/MoodBar/img"
     *                 表示为：根目录 下的 WarmHeartNetWorkResource 目录下的 MoodBar 目录下的 img 目录
     *                 最后是，将文件存在 img 目录下
     *                 <example/>
     * @param file 文件
     */
    public static String uploadFile(String targetPath, MultipartFile file) throws IOException {

        String finalPath = null;
        String suffixName = null;
        String fileName = null;
        if(file != null){

            //获取照片的名字
            fileName = file.getOriginalFilename();

            //获取后缀
            assert fileName != null;
            suffixName = fileName.substring(fileName.lastIndexOf("."));
            String uuid = UUID.randomUUID().toString();
            fileName = uuid + suffixName;

            //拼接最终路径
            finalPath = DATABASE_BASE_PATH + targetPath + "/" + fileName;

            //调用内部方法，上传文件
            boolean isOK = uploadFile(targetPath, fileName, file.getInputStream());
            if(isOK){
                return finalPath;
            } else {
                return null;
            }
        } else{
            return null;
        }
    }


    /**
     * 获取文件名 （只能返回文件名中不存在 / 的文件名：/xxx/132-a36.jpg）
     * @param filePath 文件的路径
     * @return 返回文件名
     */
    public static String getFileName(String filePath){
        return filePath.substring(filePath.lastIndexOf("/") + 1);
    }


    /**
     * 获取文件后缀名
     * @param originalFilename 文件名
     * @return 后缀名
     */
    public static String getSuffixName(String originalFilename){
        return originalFilename.substring(originalFilename.lastIndexOf("."));
    }


    /**
     * SSH_SFTP上传文件
     *
     * @param targetPath 目标路径  /xxx/xxx
     * @param fileName 文件名（有后缀） xxx.txt
     * @param inputStream 文件的输入流
     * @return true：成功
     *         false：失败
     */
    private static boolean uploadFile(String targetPath,String fileName,InputStream inputStream){
        try{

            //创建连接对象
            JSch jsch = new JSch();
            // 建立SSH连接，并指定SSH服务器的IP和端口号和密码
            session = jsch.getSession(USER_NAME, HOST, PORT);
            session.setPassword(EncryptionUtil.decrypt(PASSWORD,"dxfrbynklopdfh)*^$#@!~124567890f"));

            // 关闭主机key检查
            session.setConfig("StrictHostKeyChecking", "no");

            // 建立连接
            session.connect();

            // 打开SFTP通道
            Channel channel = session.openChannel("sftp");
            channel.connect();

            // 获取SFTP通道
            sftp = (ChannelSftp)channel;

            //设置文件名的编码类型（支持中文目录、文件名）
            sftp.setFilenameEncoding("UTF-8");

            //判断目录是否存在，不存在则创建
            if(makeIfNoExistDirs(sftp, targetPath)){
                //保证：目录存在 或 不存在的目录已经被创建
                //上传文件
                sftp.put(inputStream,BASE_PATH + targetPath + "/" + fileName);
            } else {
                return false;
                //表示创建目录出错
            }

            //文件上传成功
            return true;

        } catch (Exception e){
            //连接出错
            return false;

        } finally {
            //关闭连接
            if(sftp != null){
                sftp.disconnect();
            }
            if(session != null){
                session.disconnect();
            }
        }
    }

    /**
     * 下载文件
     * @param targetPath 目标路径 /xxx/xxx
     * @param fileName 文件名（带后缀）
     * @param out 输出流
     */
    public static boolean downloadFile(String targetPath,String fileName,OutputStream out) {
        try{

            //创建连接对象
            JSch jsch = new JSch();
            // 建立SSH连接，并指定SSH服务器的IP和端口号和密码
            session = jsch.getSession(USER_NAME, HOST, PORT);
            session.setPassword(EncryptionUtil.decrypt(PASSWORD,"dxfrbynklopdfh)*^$#@!~124567890f"));

            // 关闭主机key检查
            session.setConfig("StrictHostKeyChecking", "no");

            // 建立连接
            session.connect();

            // 打开SFTP通道
            Channel channel = session.openChannel("sftp");
            channel.connect();

            // 获取SFTP通道
            sftp = (ChannelSftp)channel;

            //设置文件名的编码类型（支持中文目录、文件名）
            sftp.setFilenameEncoding("UTF-8");

            //下载文件
            sftp.get(BASE_PATH + targetPath + "/" + fileName,out);

            //下载成功
            return true;
        } catch (Exception e){

            //下载文件失败
            return false;
        } finally {
            //关闭连接
            if(sftp != null){
                sftp.disconnect();
            }
            if(session != null){
                session.disconnect();
            }
        }
    }

    /**
     * SSH_SFTP删除文件
     * @param targetPath 目标路径
     * @param fileName 文件名
     * @return true：删除成功
     *         false：删除失败
     */
    public static boolean deleteFile(String targetPath,String fileName){
        try{

            //创建连接对象
            JSch jsch = new JSch();
            // 建立SSH连接，并指定SSH服务器的IP和端口号和密码
            session = jsch.getSession(USER_NAME, HOST, PORT);
            session.setPassword(EncryptionUtil.decrypt(PASSWORD,"dxfrbynklopdfh)*^$#@!~124567890f"));

            // 关闭主机key检查
            session.setConfig("StrictHostKeyChecking", "no");

            // 建立连接
            session.connect();

            // 打开SFTP通道
            Channel channel = session.openChannel("sftp");
            channel.connect();

            // 获取SFTP通道
            sftp = (ChannelSftp)channel;

            //设置文件名的编码类型（支持中文目录、文件名）
            sftp.setFilenameEncoding("UTF-8");

            sftp.rm(BASE_PATH + targetPath + "/" + fileName);

            //删除成功
            return true;
        } catch (Exception e){

            //删除失败
            return false;
        } finally {
            //关闭连接
            if(sftp != null){
                sftp.disconnect();
            }
            if(session != null){
                session.disconnect();
            }
        }
    }

    /**
     * 创建不存在的目录（内部调用）
     *
     * @param sftp sftp 连接对象
     * @param path 目标目录 --- 不确定存在的目录
     * @return true 创建目录成功 或 目录存在
     * false 创建目录失败
     */
    private static boolean makeIfNoExistDirs(ChannelSftp sftp, String path){
        byte exist = isExist(sftp, BASE_PATH + path);
        if(exist == 0){
            //获取所有，目录
            String[] dirs = path.split("/");
            String temp = BASE_PATH;
            for(String dir : dirs){
                if (dir == null || dir.isEmpty()) {
                    //如果目录空，就继续
                    continue;
                }
                temp += "/" + dir;
                byte t = isExist(sftp, temp);
                if(t == 0){
                    //如果是目录不存在
                    try {
                        //创建目录
                        sftp.mkdir(temp);
                    } catch (SftpException e2) {
                        System.out.println("目录创建失败！");
                        return false;
                    }
                } else if (t == -1){
                    //进入目录失败
                    return false;
                }
            }
            return true; //不存在的目录也创建完成（保证目录存在）
        } else {
            return exist == 1;
        }
    }

    /**
     * 判断目录是否存在（内部调用）
     *
     * @param sftp sftp 连接对象
     * @param path 完整路径
     * @return 0 目录不存在；1 目录存在；-1 其他类型错误
     */
    private static byte isExist(ChannelSftp sftp,String path){
        try {
            sftp.cd(path);
        } catch (SftpException e) {
            if(e.id == 2){
                //目录不存在错误
                return 0;
            } else {
                System.out.println("其他错误");
                return -1;
            }
        }
        return 1;  //目录存在
    }

/*    public static SftpProgressMonitor getMonitor(){
        return new SftpProgressMonitor(){
            @Override
            public void init(int op, String src, String dest, long max) {
                System.out.println("开始传输");
            }

            @Override
            public boolean count(long count) {
                // 这里可以输出下载的进度，例如：
                System.out.println("传输进度");
                return true;
            }

            @Override
            public void end() {
                System.out.println("传输完成");
            }
        };

    }*/


    /*@Override
    public void destroy() throws Exception {
        sftp.disconnect();
        session.disconnect();
    }*/
}
