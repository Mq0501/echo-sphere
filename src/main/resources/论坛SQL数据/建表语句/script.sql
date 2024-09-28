create table forumtext
(
    id              int auto_increment comment '主键 id自增'
        primary key,
    userId          int                       null comment '发帖用户的id',
    textTitle       varchar(30)               null comment '标题不超过15个字',
    text            longtext                  null comment '文本内容',
    textImgPath     varchar(1000)             null comment '上传的照片路径',
    textVideoPath   varchar(1000)             null comment '上传的视频路径',
    kindOfForumText varchar(20)               null comment '发帖的标签，10个字',
    isDraft         enum ('0', '1')           null comment '是否为草稿，0 不是草稿 ，1 是草稿',
    time            varchar(30) default '0'   null comment '定时发布的时间',
    putTime         varchar(30)               null comment '贴子的发布时间',
    isOnlyMe        enum ('0', '1')           null comment '是否仅自己看',
    likeCount       int                       null comment '记录点赞数',
    viewCount       int                       null comment '浏览量',
    collectionCount int                       null comment '被收藏数',
    commentCount    int                       null comment '被评论数',
    isIllegal       enum ('0', '1', '2', '3') null comment '0：已发布，审核通过
             1：被举报
             2：待审核
             3：审核不通过',
    sendUserVatar   varchar(1000)             null comment '发贴用户头像',
    userNickname    varchar(10)               null comment '用户昵称'
)
    comment '贴子';

create table messageandcomment
(
    id              int auto_increment comment '主键id 自增'
        primary key,
    sendId          int                     null comment '发送私信或评论的用户id',
    sendVatar       varchar(1000)           null comment '发送用户头像',
    sendNickname    varchar(10)             null comment '发送者用户昵称',
    context         text                    null comment '私信和评论的内容',
    receiveId       int                     null comment '接收私信的用户或被评论的作品',
    receiveVatar    varchar(1000)           null comment '接收的用户头像',
    receiveNickname varchar(10)             null comment '接收者用户昵称',
    time            varchar(30)             null comment '举报时间',
    flag            enum ('0', '1', '2')    null comment '标记，0 表示为私信 1 表示为评论 2 为举报信',
    forumId         int                     null comment '被举报贴子id',
    checkTime       varchar(30) default '0' null comment '查看私信的时间，默认为0',
    forumImg        varchar(1000)           null comment '通知评论时携带的贴子图片',
    typeOfViolation varchar(10)             null comment '举报时带有的违规类型'
)
    comment '私信';

create table topic
(
    id            int auto_increment comment '主键id，自增'
        primary key,
    title         varchar(20)     null comment '话题标题',
    participate   int             null comment '参与度',
    viewVolume    int             null comment '浏览量',
    introduce     varchar(105)    null comment '话题简介',
    createTime    varchar(100)    null,
    isCreate      enum ('0', '1') null comment '0 表示新创建的话题，1 表示已经创建过的话题',
    tempIntroduce varchar(105)    null comment '暂时的话题简介，将要修改的话题简介',
    userId        int             null comment '创建话题的人的id',
    isCheckTopic  enum ('0', '1') null comment '0表示待审核的话题，1表示审核同通过的话题'
)
    comment '话题';

create table user
(
    id        int auto_increment comment '主键 id自增'
        primary key,
    nickname  varchar(10)     null comment '用户的昵称',
    email     varchar(20)     null comment '邮箱',
    password  varchar(30)     null comment '密码',
    gender    char            null comment '性别',
    vatar     varchar(1000)   null comment '头像',
    introduce char(200)       null comment '用户的自我介绍',
    isIllegal enum ('0', '1') null comment '是否被举报，0：没有被举报，1：被举报'
)
    comment '用户';

create table collection
(
    id      int auto_increment comment '收藏id主键自增'
        primary key,
    userId  int null comment '用户id',
    forumId int null comment '收藏作品id',
    constraint foreignKeyOfColluctionToForum
        foreign key (forumId) references forumtext (id)
            on update cascade on delete cascade,
    constraint foreignKeyOfColluctionToUser
        foreign key (userId) references user (id)
            on update cascade on delete cascade
)
    comment '收藏';

create table follow
(
    id             int auto_increment comment '主键id'
        primary key,
    userId         int null comment '关注的人',
    followedUserId int null comment '被关注的人',
    constraint foreignKeyOfFollowToFollowUserId
        foreign key (followedUserId) references user (id)
            on update cascade on delete cascade,
    constraint foreignKeyOfFollowToUser
        foreign key (userId) references user (id)
            on update cascade on delete cascade
)
    comment '关注记录表';

create table liketable
(
    id      int auto_increment comment '主键自增'
        primary key,
    userId  int null comment '用户id',
    forumId int null comment '被点赞作品id',
    constraint foreignKeyOfLiketableToUserId
        foreign key (userId) references user (id)
            on update cascade on delete cascade
)
    comment '点赞记录表';

create table topic_forumtext
(
    id      int auto_increment comment '主键id，自增'
        primary key,
    topicId int null comment '话题id',
    forumId int null comment '属于该话题的贴子id',
    userId  int null comment '发帖的用户id',
    constraint foreignKeyOfTopicToForumId
        foreign key (forumId) references forumtext (id)
            on update cascade on delete cascade,
    constraint foreignKeyOfTopicToTopicId
        foreign key (topicId) references topic (id)
            on update cascade on delete cascade,
    constraint foreignKeyOfTopicToUserId
        foreign key (userId) references user (id)
            on update cascade on delete cascade
)
    comment '关联话题和贴子的表';

create table topic_user
(
    id      int auto_increment comment '主键id，自增'
        primary key,
    topicId int null comment '话题id',
    userId  int null comment '参与该话题的用户id',
    constraint foreignKeyOftopic_userToUserId
        foreign key (userId) references user (id)
            on update cascade on delete cascade
)
    comment '关联话题和用户的表';


