create table audit_records
(
    id          int auto_increment comment '主键自增'
        primary key,
    type        varchar(20)    null comment '记录类型（心情吧，专家审核...）',
    information varchar(10000) null comment '审核的内容信息',
    time        varchar(30)    null comment '记录时间',
    audit_state int            null comment '-1：审核不通过记录，1：审核通过记录',
    user_id     int            null comment '被审核用户id'
)
    comment '审核记录表';

create table carousel
(
    id           int auto_increment
        primary key,
    url          varchar(255) null,
    redirect_url varchar(255) null,
    status       int          null,
    create_by    varchar(255) null,
    update_by    varchar(255) null,
    create_time  datetime     null,
    update_time  datetime     null
);

create table comments
(
    id                  int auto_increment
        primary key,
    post_id             int         not null,
    comment_user_id     int         not null,
    comment             text        not null,
    comment_create_time varchar(30) not null,
    send_user_id        int         null
)
    comment '存储用户对帖子或漂流瓶的评论';

create table consumption_record
(
    id               int auto_increment comment '主键'
        primary key,
    user_id          int          null comment '用户id',
    money            int          null comment '金额',
    consume_describe varchar(100) null comment '消费描述',
    state            int          null comment '-1 为消费，1 为充值',
    consume_time     varchar(30)  null comment '消费时间'
)
    comment '消费记录';

create table depression_posts
(
    postId     int auto_increment
        primary key,
    userId     int                                 not null,
    content    text                                not null,
    created_at timestamp default CURRENT_TIMESTAMP null
)
    comment '存储用户在抑郁释放区发布的帖子';

create table drift_bottles
(
    bottleId int auto_increment
        primary key,
    userId   int                  not null,
    content  text                 not null,
    opened   tinyint(1) default 0 null,
    sentAt   varchar(20)          null
)
    comment '存储用户扔出的漂流瓶';

create table drift_bottles_dto
(
    bottle_id      int          null,
    content        text         null,
    post_data_path varchar(100) null,
    user_id        int          null
);

create table friends
(
    id            int auto_increment comment '主键'
        primary key,
    user_id       int                                           null comment '用户的id',
    friend_id     int                                           null comment '好友的id',
    simple_text   varchar(20) default '申请人很懒，什么也么留下' null comment '简介',
    time          varchar(30)                                   null comment '创建时间',
    examine_state int                                           null comment '审核状态：-1 拒绝加好友 ，0 待同意 ，1 同意加好友 ,对方的id：我把对方删除了'
)
    comment '好友表';

create table gratitude_post_dto
(
    content text null
);

create table gratitude_wall
(
    wallId      int auto_increment
        primary key,
    UserId      int                                  not null,
    content     text                                 not null,
    isAnonymous tinyint(1) default 0                 null,
    created_at  timestamp  default CURRENT_TIMESTAMP null,
    sendId      int                                  null
)
    comment '存储用户对某人的感恩贴';

create table group_chat
(
    id                   int auto_increment comment '主键，自增'
        primary key,
    create_group_user_id int          null comment '创建板块的用户id （为版主）',
    group_name           varchar(10)  null comment '板块名',
    group_details        varchar(100) null comment '板块的详情',
    group_create_time    varchar(30)  null comment '创建时间',
    examine_state        int          null comment '审核状态：0 不通过审核、1 待审核、2 审核通过'
)
    comment '群聊板块';

create table group_chat_groups
(
    id                  int auto_increment comment '主键，自增'
        primary key,
    block_id            int          null comment '板块id',
    create_user_id      int          null comment '群主id',
    group_name          varchar(10)  null comment '群聊名，10个字符',
    group_details       varchar(100) null comment '群聊的详情',
    group_head_portrait varchar(150) null comment '群头像',
    create_time         varchar(30)  null comment '创建时间'
)
    comment '群聊的群';

create table group_chat_message
(
    id                             int auto_increment comment '主键，自增'
        primary key,
    block_id                       int          null comment '板块id',
    group_id                       int          null comment '群聊id',
    member_id                      int          null comment '群成员id',
    member_message                 varchar(100) null comment '对话内容',
    group_chat_message_create_time varchar(30)  null comment '发信息的时间'
)
    comment '群聊聊天内容表';

create table group_chat_user
(
    id                     int auto_increment comment '主键，自增'
        primary key,
    block_id               int         null comment '板块id',
    group_id               int         null comment '群聊id',
    participate_user_id    int         null comment '参与的用户id',
    is_forbidden_speech    int         null comment '是否被禁言 0 没有；1 被禁言',
    role                   varchar(6)  null comment 'member（普通用户）/leader（群主）限制访问接口',
    is_pass                int         null comment '群主是否同意 ， 1 同意，-1 同意意，0 待同意',
    application_time       varchar(20) null comment '申请时间',
    application_context    varchar(30) null comment '入群申请',
    last_read_message_time varchar(20) null comment '最后一次阅读信息的时间',
    is_online              int         null comment '是否在线，0 不在线，1 在线'
)
    comment '参与群聊的用户表';

create table help
(
    id                 int auto_increment comment '主键'
        primary key,
    help_user_id       int            null comment '请求帮助人id',
    help_data_path     varchar(150)   null comment '图片等数据路径',
    help_text          varchar(200)   null comment '求助文本内容',
    help_money         int            null comment '帮助酬劳',
    help_is_solve      int            null comment '是否已解决： 0 为解决；1 已解决',
    help_best_solution int default -1 null comment '提供最佳解决方案的用户id',
    examine_state      int            null comment '审核状态：0 不通过审核、1 待审核、2 审核通过',
    is_legitimate      int            null comment '是否违规：0 没有违规 ；1 举报违规；2 违规',
    time               varchar(20)    null comment '发布帮助时间'
)
    comment '求助模块';

create table help_solution
(
    id                 int auto_increment comment '主键'
        primary key,
    help_id            int          null comment '问题id',
    solution_user_id   int          null comment '提供方案的用户id',
    solution_content   varchar(200) null comment '具体方案内容',
    solution_data_path varchar(150) null comment '具体方案文件内容',
    time               varchar(20)  null comment '帮助时间'
)
    comment '解决求助的方案表';

create table mentalknowledge
(
    id       int auto_increment
        primary key,
    typeName varchar(500) null
);

create table mentalknowledgepost
(
    id             int auto_increment
        primary key,
    article        text         null,
    post_data_path varchar(500) null,
    is_legitimate  int          null,
    title          varchar(500) null,
    type_name      varchar(150) null,
    examine_state  int          null,
    selected       varchar(150) null,
    create_time    varchar(50)  null
)
    comment '心理知识文章';

create table message
(
    id                  int auto_increment comment '主键，自增'
        primary key,
    from_user_id        int           null comment '用户id--发送者',
    from_user_message   varchar(1000) null comment '发送信息的内容',
    to_user_id          int           null comment '用户id--接收者',
    message_create_time varchar(30)   null comment '发信息的时间',
    is_read_already     int           null comment '是否已读: 0 未读，1 已读',
    is_delete           int default 1 null
)
    comment '用户一对一私聊表 & 用户-专家咨询（离线）表';

create table mood_bar
(
    id        int auto_increment comment '主键，自增'
        primary key,
    type_name varchar(10) null comment '心情吧的类型'
)
    comment '心情吧';

create table mood_bar_comment
(
    id                  int auto_increment comment '主键，自增'
        primary key,
    post_id             int         null comment '贴子id，-号为二级评论，是一级评论的id',
    comment_user_id     int         null comment '评论用户id',
    comment             varchar(30) null comment '评论内容',
    comment_create_time varchar(30) null comment '评论的时间'
)
    comment '心情吧的评论';

create table mood_bar_post
(
    id               int auto_increment comment '主键，自增'
        primary key,
    put_user_id      int          null comment '发帖人id',
    post_type        int          null comment '贴子类型的id',
    title            varchar(15)  null comment '标题,至少一个字',
    post_data_path   varchar(150) null comment '贴子图片等数据路径',
    post_text        varchar(800) null comment '贴子文本内容数据',
    post_create_time varchar(30)  null comment '发贴的时间',
    examine_state    int          null comment '审核状态：0 不通过审核、1 待审核、2 审核通过',
    is_legitimate    int          null comment '是否违规：0 没有违规 ；1 举报违规；2 违规'
)
    comment '心情吧的贴子';

create table psychological_knowledge
(
    id             int auto_increment comment '主键，自增'
        primary key,
    type_knowledge varchar(10) null comment '心理知识类型'
)
    comment '心理知识';

create table psychological_knowledge_post
(
    id               int auto_increment comment '主键，自增'
        primary key,
    post_type        int          null comment '心理知识类型的id',
    post_data_path   varchar(150) null comment '图片等数据路径',
    post_text        varchar(800) null comment '文本内容数据',
    post_create_time varchar(30)  null comment '发贴的时间'
)
    comment '心理知识贴子（仅由管理员发布）';

create table release_post
(
    id               int auto_increment comment '主键自增'
        primary key,
    put_user_id      int                  null,
    post_type        int                  null,
    post_data_path   varchar(500)         null,
    post_text        text                 null,
    post_create_time varchar(50)          null,
    examine_state    int                  null,
    is_legitimate    int                  null,
    opened           tinyint(1) default 0 null,
    is_anonymous     varchar(30)          null
);

create table releasearea
(
    release_area_id int         null,
    type_name       varchar(30) null
);

create table user
(
    id             int auto_increment comment '主键自增'
        primary key,
    account        varchar(20)               null comment '账户 （约束：不可重复',
    password       varchar(80)               null comment '密码',
    nickname       varchar(5)                null comment '昵称，（约束：不可重复）',
    age            int        default 18     null comment '年龄，（默认 18岁）',
    sex            char       default '男'   null comment '性别 男/女，（默认 男）',
    role           varchar(7) default 'user' null comment 'user/VIP/SVIP/manager  限制访问接口，（默认 user）',
    SVIPExpiration varchar(25)               null comment 'SVIP的截止时间',
    is_legitimate  int        default 0      null comment '是否违规： 0 没有违规 ；1 举报违规；2 违规，（默认 0）',
    is_expert      int        default 0      null comment '是否是专家 0 否 1 是（默认是 0）',
    money          int        default 0      null comment '虚拟货币，（默认 0）',
    head_portrait  varchar(150)              null comment '用户头像',
    version        int        default 0      null comment '版本号',
    is_online      int        default 0      null comment '是否在线：0 不在线；1 在线',
    constraint account
        unique (account),
    constraint nickname
        unique (nickname)
)
    comment '用户表';

create table user_expert_type
(
    id            int auto_increment comment '主键，自增'
        primary key,
    expert_id     int          null comment '专家用户主键 （一个专家可以对应多个咨询类型）',
    type          varchar(10)  null comment '咨询类型',
    consult_fees  int          null comment '咨询费用',
    expert_score  double       null comment '专家的评分（满分 10）',
    is_complaint  int          null comment '是否被投诉: 0 没有被投诉；1 被投诉',
    examine_state int          null comment '审核状态：0 不通过审核、1 待审核、2 审核通过',
    time          varchar(30)  null comment '申请时间',
    introduction  varchar(100) null,
    prove_file    varchar(150) null comment '证明文件路径'
)
    comment '用户-专家类型表(专家咨询室)';

create table warm_heart_download
(
    id            int auto_increment comment '主键'
        primary key,
    type_download varchar(10) null comment '下载分类'
)
    comment '温心下载';

create table warm_heart_download_resource
(
    id                      int auto_increment comment '主键'
        primary key,
    resource_user_id        int          null comment '上传资源的用户id',
    resource_type           int          null comment '下载分类的id',
    resource_post_data_path varchar(150) null comment '图片等数据路径',
    resource_post_text      varchar(100) null comment '简介',
    resource_money          int          null comment '下载的价格',
    examine_state           int          null comment '审核状态：0 不通过审核、1 待审核、2 审核通过',
    is_legitimate           int          null comment '是否违规：0 没有违规 ；1 举报违规；2 违规',
    time                    varchar(30)  null comment '上传时间',
    file_size               int          null comment '文件大小'
)
    comment '下载资源';

create table warm_heart_download_shopping_cart
(
    id       int auto_increment comment '主键id'
        primary key,
    user_id  int null comment '用户的信息',
    goods_Id int null comment '商品id'
)
    comment '购物车';

create table website_customer_service
(
    id                        int auto_increment comment '主键'
        primary key,
    service_from_user_id      int          null comment '用户id--发送者',
    service_from_user_message text         null comment '发送内容',
    message_create_time       varchar(30)  null comment '发信息的时间',
    is_read_already           varchar(150) null comment '是否已读： 0 未读，1 已读',
    issue_img                 varchar(150) null comment '问题截图'
)
    comment '网站客服';

create table website_customer_service_request
(
    id                   int auto_increment comment '主键自增'
        primary key,
    service_from_user_id int          null,
    message_request_time varchar(500) null,
    message_from_service text         null,
    photo_from_service   varchar(500) null,
    is_read_already      varchar(150) null,
    issue_id             int          null
);


