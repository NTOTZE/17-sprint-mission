package com.sprint.mission.discodeit.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping(path = "/api/binaryContent")
@RequiredArgsConstructor
public class BinaryContentController {

    /// 바이너리 파일 1개 조회
    /// ResponseEntity BinaryContent findbyid - 쿼리binaryContentId


    /// 바이너리 파일 여러개 조회
    /// ResponseEntity List BinaryContent findAllByIds - 쿼리 binaryContentIds


}
