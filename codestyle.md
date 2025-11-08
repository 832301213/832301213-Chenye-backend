来源：https://google.github.io/styleguide/javaguide.html

# 代码规范

本文档基于 Google Java Style Guide（谷歌 Java 编码规范），并结合 Spring Boot 与 MyBatis-Plus 的常见实践进行补充约定。

## 总体原则

- 使用 Java 8 及以上语法特性时，遵循官方文档的最佳实践，确保可读性优先。
- 所有代码需保持自解释性，避免魔法数字，必要时通过常量或注释说明。
- 对公共 API、核心流程和关键业务场景编写单元或集成测试。

## 项目结构

- `src/main/java` 按照分层架构组织：`controller`、`service`、`service/impl`、`mapper`、`entity`、`config`、`common` 等。
- `src/main/resources/mapper` 存放 XML 映射文件，与对应 `Mapper` 接口同名。
- 业务模块较大时，可在 `com.company.project.module` 下再分领域目录，保持包结构与业务边界一致。

## 命名约定

- 类名使用帕斯卡命名（PascalCase），接口以名词或形容词结尾，如 `UserService`、`UserMapper`。
- 方法名、变量名使用驼峰命名（lowerCamelCase），常量使用全大写加下划线，如 `MAX_RETRY_TIMES`。
- 枚举常量使用全大写，必要时增加描述字段。
- 测试类以待测类名加 `Test` 结尾，测试方法以 `should`/`when`/`then` 等语义化前缀描述。

## 格式化规则

- 每行最大长度 100 列，超长表达式使用合理换行，链式调用每级独立成行。
- 缩进使用 4 个空格，不使用 Tab。
- 花括号与控制语句同行，如 `if (condition) {`，空块使用 `{}` 表示。
- 对于多参数方法调用，参数列表可按逻辑分组换行，并与首行对齐。
- 使用空行分隔逻辑段落：类成员之间至少空 1 行，同类型成员成组出现。

## 注释与文档

- 对外公开类、接口与复杂方法使用 Javadoc，描述用途、参数与返回值。
- 对实现细节、业务规则或临时代码使用行内注释，避免与代码重复。
- TODO/FIXME 注释需附带责任人或跟踪信息，如 `TODO(pizhai): 描述原因`。

## Spring Boot 约定

- 使用构造器注入依赖，避免字段注入；必要时配合 `@RequiredArgsConstructor`。
- 配置类以 `@Configuration` 标注，方法级别 Bean 以 `@Bean`，命名体现用途。
- 控制器使用 `@RestController`，请求映射采用语义化路径，HTTP 动词匹配业务意图。
- 校验使用 `javax.validation` 注解并结合 `@Valid`/`@Validated`，错误统一封装处理。
- 全局异常处理集中在 `@RestControllerAdvice`，对外返回一致格式。

## MyBatis-Plus 约定

- `Mapper` 接口继承 `BaseMapper<Entity>`，自定义 SQL 优先考虑 Wrapper；复杂查询使用 XML。
- XML 中命名空间与接口全限定名一致，SQL 标签遵循 `select/update/insert/delete` 标准顺序。
- 使用 `${}` 时需审查 SQL 注入风险，默认使用 `#{}`。
- 更新语句需显式列出字段，避免使用 `*`。
- 分页、排序统一使用 MyBatis-Plus 提供的工具类，禁止手动拼接分页 SQL。

## 日志规范

- 使用 `slf4j`，注入方式为 `private static final Logger log = LoggerFactory.getLogger(ClassName.class);` 或 `@Slf4j` 注解。
- 日志内容应包含上下文关键信息，避免敏感信息落盘。
- 使用参数化日志占位符，避免字符串拼接：`log.info("User id={}, status={}", userId, status);`。
- 错误日志需记录异常堆栈 `log.error("...", exception);`。

## 测试规范

- 单元测试使用 JUnit 5，配合 AssertJ 或 Hamcrest 断言库。
- Service 层测试可使用 Mockito，Repository 层测试可使用内存数据库或 Testcontainers。
- 集成测试建议使用 `@SpringBootTest`，保证环境隔离，必要时使用随机端口。
- 测试命名遵循 `methodUnderTest_condition_expectedResult`，确保目的清晰。

## 提交与代码审查

- 提交信息使用祈使句，前缀模块名或范围，如 `feat(user): ...`。
- 在发起合并前确保通过本地编译、测试、代码格式化和静态检查。
- 代码审查重点关注正确性、可读性、可维护性以及性能影响。

## 自动化工具建议

- 使用 `spotless` 或 `google-java-format` 自动格式化 Java 代码。
- 使用 `Checkstyle` 或 `SonarLint` 进行静态检查。
- 在 CI 中集成单元测试、覆盖率统计、依赖漏洞扫描。

