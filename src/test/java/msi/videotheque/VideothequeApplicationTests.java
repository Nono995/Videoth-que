package msi.videotheque;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import msi.videotheque.controller.ActorController;
import msi.videotheque.controller.CategoryController;
import msi.videotheque.controller.FilmController;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class VideothequeApplicationTests {

	@Autowired
	private ActorController actorController;

	@Autowired
	private FilmController filmController;

	@Autowired
	private CategoryController categoryController;

	@Test
	void contextLoads() {
		assertThat(actorController).isNotNull();
		assertThat(filmController).isNotNull();
		assertThat(categoryController).isNotNull();
	}

}

