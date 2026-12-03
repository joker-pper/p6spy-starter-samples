package io.github.joker.pper.p6spy.jpa.sample;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * H2测试
 */
@ActiveProfiles({"h2"})
@SpringBootTest
public class GoodsRepositoryH2Test extends GoodsRepositoryBaseTest {

}
