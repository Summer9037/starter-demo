# starter-demo · W1 Day 3 预习代码包

> 用途：7/16 周四 19:30-21:00 学习 **Spring Boot Starter + 自动配置原理** 时的参考代码
> 路径：主人本地建议放 `D:\W1\starter-demo\`（与 aop-demo 平级）

---

## 🚀 19:30 开干 3 步走

> ⚠️ **不需要 Spring Initializr**（公司内网 / Community 版 / 插件问题统统不踩），tar.gz 就是完整工程

### 步骤 1：解压到本地（2 min）
```powershell
# PowerShell 自带 tar（Win10 1803+ 都有）
mkdir D:\W1\starter-demo
tar -xzf D:\下载\starter-demo.tar.gz -C D:\W1\starter-demo
```

### 步骤 2：IDEA 打开工程（5 min）
1. IDEA → **File → Open** → 选 `D:\W1\starter-demo\pom.xml` → **Open as Project**
2. 等右下角 Maven 同步完（首次约 2-3min，看网络）
3. 工程结构应该是：
   ```
   starter-demo/
   ├── pom.xml
   ├── .gitignore
   ├── src/main/java/com/example/starter/
   │   ├── StarterDemoApplication.java    ← 启动类
   │   ├── HelloService.java
   │   ├── HelloProperties.java
   │   └── HelloAutoConfiguration.java   ← ⭐ 自动配置核心
   └── src/main/resources/
       ├── application.yml
       └── META-INF/spring/
           └── org.springframework.boot.autoconfigure.AutoConfiguration.imports   ← ⭐ 关键
   ```

### 步骤 3：跑起来（2 min）
1. IDEA 右键 `StarterDemoApplication.java` → Run
2. 控制台应该看到：
   ```
   ===== 容器里所有 hello 相关 Bean =====
   hello-com.example.starter.HelloProperties
   helloService
   ===== 调用 HelloService =====
   Hello, Summer~
   ```
3. ✅ 成功！

---

## 🧪 4 个验证实验（5+5+5+5=20 min）

### 实验 1：把开关关掉
改 `application.yml`：
```yaml
hello:
  enabled: false    ← 改成 false
```
重启 → 应该报 `NoSuchBeanDefinitionException: No qualifying bean of type 'HelloService'`

### 实验 2：把开关打开又好了
改回 `enabled: true` → 重启 → 又是 `Hello, Summer~`

### 实验 3：用户自定义 Bean 优先（@ConditionalOnMissingBean 兜底）
在启动类加：
```java
@SpringBootApplication
public class StarterDemoApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(StarterDemoApplication.class, args);
        System.out.println(ctx.getBean(HelloService.class).greet("Summer"));
    }
    
    // 用户自定义的 Bean
    @Bean
    public HelloService myHelloService() {
        return new HelloService(" [用户自定义]");
    }
}
```
重启 → 打印 `Hello, Summer [用户自定义]`，**自动配置的 HelloService 被跳过**（铁律验证）

### 实验 4：--debug 看 Conditions Evaluation Report
`application.yml` 打开 `debug: true`，重启看控制台，找 `HelloAutoConfiguration` 的 Positive matches。

---

## ⚠️ 关键避坑（**比代码还重要**）

1. **`AutoConfiguration.imports` 文件夹路径必须严格**：
   `src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
   - **不是** `META-INF/META-INF/...`
   - **不是** `META-INF/spring.factories`（那是 2.x）
   - **不是** `resources/META-INF/...`（拼写错了 = 不生效）

2. **IDEA Mark Directory as Resources Root**：
   如果新建 imports 文件后，编译时它没进 jar → 右键 `src/main/resources` → Mark Directory as → **Resources Root**

3. **Java 21 vs Java 17**：
   pom.xml 写的是 `21`，本地 IDEA Project SDK 也要是 21。aop-demo 已经用了 21，**保持一致**。

4. **不要勾 web starter**：
   本节不需要 web 容器，跑 main 方法就能验证。如果勾了 web，跑出来要等 Tomcat 启动 5 秒，看着心慌。

---

## 📁 当前云端文件结构

```
W1/starter-demo/
├── README.md                                              ← 本文件
├── pom.xml                                                ← Spring Boot 3.3.0 + Java 21
├── .gitignore                                             ← 标准模板
└── src/main/
    ├── java/com/example/starter/
    │   ├── StarterDemoApplication.java                    ← 启动类（含 Bean 验证代码）
    │   ├── HelloService.java                              ← 业务服务
    │   ├── HelloProperties.java                           ← @ConfigurationProperties 绑定 yml
    │   └── HelloAutoConfiguration.java                    ← @AutoConfiguration 4 段式
    └── resources/
        ├── application.yml                                ← server.port=8081, hello.suffix="~"
        └── META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
                                                              ← 一行：com.example.starter.HelloAutoConfiguration
```

---

## 🎯 收官检查（打完勾今晚就 OK）

- [ ] 工程能启动，控制台打印 `Hello, Summer~`
- [ ] 关掉 `hello.enabled=false` 启动报 NoSuchBeanDefinitionException
- [ ] 用户自定义 `@Bean HelloService` 优先级 > 自动配置（实验 3）
- [ ] `--debug` 启动能看到 `HelloAutoConfiguration matched`
- [ ] git commit + 推 GitHub（仓库名 `starter-demo`）
- [ ] 笔记末尾追加实战记录

---

_生成时间：2026-07-16 18:36_
_配套学习笔记：`W1/W1-学习笔记.md` → Day 3 章节_
