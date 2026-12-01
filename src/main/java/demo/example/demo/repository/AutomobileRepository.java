
package demo.example.demo.repository;

import demo.example.demo.model.Automobile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutomobileRepository
        extends JpaRepository<Automobile, String> {

}
