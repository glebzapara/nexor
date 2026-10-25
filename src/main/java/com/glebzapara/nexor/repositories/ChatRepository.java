package com.glebzapara.nexor.repositories;

import com.glebzapara.nexor.models.Chat;
import com.glebzapara.nexor.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, Integer> {
    List<Chat> findByUsers_Id(Integer userId);

    @Query("SELECT c FROM Chat c " +
            "JOIN c.users u1 " +
            "JOIN c.users u2 " +
            "WHERE c.type = 'PRIVATE' " +
            "AND u1.id = :userId1 " +
            "AND u2.id = :userId2 " +
            "AND SIZE(c.users) = 2")
    Optional<Chat> findPrivateChatBetweenUsers(
            @Param("userId1") Integer userId1,
            @Param("userId2") Integer userId2
    );
}
