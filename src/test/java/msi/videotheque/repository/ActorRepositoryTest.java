package msi.videotheque.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import msi.videotheque.model.Actor;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class ActorRepositoryTest {

	@Autowired
    private TestEntityManager entityManager;
     
    @Autowired
    private ActorRepository repository;

    @DisplayName("find actor by name")
    @Test
    public void findByNameContainingIgnoreCaseTest( ) {
    	//GIVEN
    	Actor actorLeo = new Actor();
    	actorLeo.setName("Leonardo");
    	entityManager.persist(actorLeo);
    	Actor actorBrad = new Actor();
    	actorBrad.setName("Brad");
    	entityManager.persist(actorBrad);

    	//WHEN
    	List<Actor> actorsSelect = repository.findByNameContainingIgnoreCase("r");

    	//THEN
    	assertThat(actorsSelect.size()).isEqualTo(2);
    }
}
