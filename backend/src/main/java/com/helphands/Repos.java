package com.helphands;

import com.helphands.Models.*;
import jakarta.persistence.LockModeType;
import java.util.*;
import org.springframework.data.jpa.repository.*;

public class Repos {
  public interface Users extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByToken(String token);
  }
  public interface Opportunities extends JpaRepository<Opportunity, String> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select o from Opportunity o where o.id = ?1")
    Optional<Opportunity> lock(String id);
  }
  public interface Applications extends JpaRepository<Application, Long> {
    List<Application> findByUserId(Long userId);
    Optional<Application> findByUserIdAndOpportunityId(Long userId, String opportunityId);
  }
  public interface Requests extends JpaRepository<HelpRequest, Long> {}
}
