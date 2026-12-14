package org.microservice.be.repository;

import org.microservice.be.entity.UserAuthEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAuthEventRepository extends JpaRepository<UserAuthEvent,Long> {
}
