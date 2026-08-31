
package org.haroldpanto.system.repository;

import org.haroldpanto.system.model.User;

public interface UserIterface {
    void create(User user);
    User findByEmail(String email);
}
