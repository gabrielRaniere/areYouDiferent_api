package com.areyoudifferent.areYouDiferentApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.areyoudifferent.areYouDiferentApi.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long>{
	public List<Comment> findAllByNoticiaId(String noticiaId);
}
