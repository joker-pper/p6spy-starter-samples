package io.github.joker.pper.p6spy.jpa.sample;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * mysql测试
 */
@ActiveProfiles({"mysql"})
@SpringBootTest
public class GoodsRepositoryMysqlTest extends GoodsRepositoryBaseTest {

}
