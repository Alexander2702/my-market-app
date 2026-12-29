package ru.yandex.practicum.mymarket.controller;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Тесты для ImageController (/images/{filename}).
 */
public class ImageControllerTest extends BaseWebMvcTest {

    @Test
    void getImage_whenFileExists_shouldReturn200AndImageContentType() throws Exception {
        mockMvc.perform(get("/images/ball.jpg"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.IMAGE_JPEG));
    }

    @Test
    void getImage_whenFileDoesNotExist_shouldReturn404() throws Exception {
        mockMvc.perform(get("/images/unknown.jpg"))
                .andExpect(status().isNotFound());
    }
}
