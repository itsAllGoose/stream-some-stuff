package com.streamer.stream_some_stuff.controller;

import com.streamer.stream_some_stuff.entities.Video;
import com.streamer.stream_some_stuff.service.VideoService;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService video){
        this.videoService = video;
    }

    @PostMapping(/"upload")
    public Mono<Video> uploadVideo(@RequestPart("file")FilePart filePart){
        return videoService.saveVideo(id);

    }
}
