package acostaBarbara.wssTasks.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import acostaBarbara.wssTasks.domain.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
	Tag findTagById(Long id);
}
