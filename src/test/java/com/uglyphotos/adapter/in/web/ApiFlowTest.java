package com.uglyphotos.adapter.in.web;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiFlowTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void createCategoryGroupPostLikeViewAndRankWithSnakeCaseContract() throws Exception {
        JsonNode signup = postJson("/api/auth/signup", """
                {
                  "email": "user@example.com",
                  "password": "password123",
                  "nickname": "tester"
                }
                """, null)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.access_token").isString())
                .andReturnJson();
        String token = signup.get("access_token").asText();

        JsonNode category = postJson("/api/admin/categories", """
                {
                  "name": "한 줄 명언",
                  "description": "짧은 문구",
                  "content_type": "TEXT",
                  "sensitivity": "NORMAL"
                }
                """, null)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.content_type").value("TEXT"))
                .andReturnJson();

        JsonNode group = postJson("/api/groups", """
                {
                  "name": "부산소마고 1학년 1반",
                  "description": "테스트 family",
                  "tier": "FAMILY",
                  "invite_code": "family-001"
                }
                """, token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.invite_code").value("family-001"))
                .andReturnJson();

        JsonNode post = postJson("/api/groups/" + group.get("id").asText() + "/posts", """
                {
                  "category_id": "%s",
                  "title": "오늘의 한마디",
                  "content": "테스트 문구",
                  "consent_checked": true
                }
                """.formatted(category.get("id").asText()), token)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.post_id").isString())
                .andExpect(jsonPath("$.like_count").value(0))
                .andExpect(jsonPath("$.view_count").value(0))
                .andReturnJson();

        postJson("/api/exposures/" + post.get("exposure_id").asText() + "/likes", "{}", token)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.like_count").value(1));

        mockMvc.perform(get("/api/exposures/" + post.get("exposure_id").asText() + "/posts")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.view_count").value(1));

        String rankings = mockMvc.perform(get("/api/groups/" + group.get("id").asText() + "/rankings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].like_count").value(1))
                .andExpect(jsonPath("$[0].view_count").value(1))
                .andReturn()
                .getResponse()
                .getContentAsString();
        assertThat(objectMapper.readTree(rankings).get(0).get("post_id").asText()).isEqualTo(post.get("post_id").asText());
    }

    private Result postJson(String url, String content, String token) throws Exception {
        var request = post(url).contentType(MediaType.APPLICATION_JSON).content(content);
        if (token != null) {
            request.header("Authorization", "Bearer " + token);
        }
        return new Result(mockMvc.perform(request));
    }

    private class Result {

        private final org.springframework.test.web.servlet.ResultActions actions;

        Result(org.springframework.test.web.servlet.ResultActions actions) {
            this.actions = actions;
        }

        Result andExpect(org.springframework.test.web.servlet.ResultMatcher matcher) throws Exception {
            actions.andExpect(matcher);
            return this;
        }

        JsonNode andReturnJson() throws Exception {
            return objectMapper.readTree(actions.andReturn().getResponse().getContentAsString());
        }
    }
}
