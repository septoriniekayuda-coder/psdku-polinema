package ac.id.polinema.organisasi_backend.config;

import ac.id.polinema.organisasi_backend.storage.FileStorageService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final FileStorageService storage;

    public WebConfig(FileStorageService storage) {
        this.storage = storage;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("http://localhost:4200")
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .allowCredentials(false);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String loc = storage.getRoot().toUri().toString();
        if (!loc.endsWith("/")) loc += "/";
        registry.addResourceHandler("/uploads/**")
            .addResourceLocations(loc);

        // Frontend Angular (satu origin) + SPA fallback ke index.html
        registry.addResourceHandler("/**")
            .addResourceLocations("classpath:/static/")
            .resourceChain(true)
            .addResolver(new PathResourceResolver() {
                @Override
                protected Resource getResource(String resourcePath, Resource location) throws IOException {
                    Resource requested = super.getResource(resourcePath, location);
                    if (requested != null) return requested;
                    if (resourcePath.startsWith("api/") || resourcePath.startsWith("uploads/")) return null;
                    return new ClassPathResource("/static/index.html");
                }
            });
    }

    @PostConstruct
    public void init() {
        storage.getRoot().toFile().mkdirs();
    }
}
