package com.douglas.voxnav.feature.session.repository;

import com.douglas.voxnav.feature.session.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, String> {
}
