package ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.repositories;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookEntityRepository extends JpaRepository<BookEntity, Long> {
}
