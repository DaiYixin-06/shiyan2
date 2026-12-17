# daiyixin_shiyan3

编程实践（二）：Maven 构建与依赖管理演示项目。

## 目录结构

```
daiyixin_shiyan3
├─ pom.xml                        项目描述文件（坐标、依赖、插件）
├─ src
│  ├─ main
│  │  ├─ java/org/example/App.java        主程序源码
│  │  └─ resources/log4j.properties        日志配置文件
│  └─ test
│     └─ java/org/example/AppTest.java     单元测试源码
└─ target                        Maven 构建输出（编译结果、jar 包，已忽略提交）
```

## 常用命令

```bash
mvn clean            清理 target 目录
mvn compile          编译主源码
mvn test             运行单元测试
mvn package          打包成 jar
mvn dependency:tree  查看依赖树
```

## 依赖

| 依赖 | 版本 | 作用域 | 用途 |
| --- | --- | --- | --- |
| log4j | 1.2.17 | compile | 控制台日志输出 |
| mysql-connector-j | 8.0.33 | compile | MySQL 驱动，验证依赖进入 classpath |
| junit | 4.13.2 | test | 单元测试 |
