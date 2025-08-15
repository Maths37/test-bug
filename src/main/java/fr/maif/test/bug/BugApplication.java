package fr.maif.test.bug;

import fr.maif.test.bug.service.BugService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
@RequiredArgsConstructor
public class BugApplication implements CommandLineRunner {
    private final BugService bugService;

    public static void main(String... args) {
        new SpringApplicationBuilder(BugApplication.class)
                .bannerMode(Banner.Mode.CONSOLE)
                .web(WebApplicationType.NONE)
                .run(args);
    }

    @Override
    public void run(String... args) {
        bugService.test();
    }
}
