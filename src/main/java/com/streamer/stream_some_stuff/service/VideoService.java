package com.streamer.stream_some_stuff.service;

import com.streamer.stream_some_stuff.entities.Video;
import com.streamer.stream_some_stuff.repository.VideoRepository;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    VideoService(VideoRepository videoRepository){
        this.videoRepository = videoRepository;
    }

    public Mono<Video> saveVideo(Video video){
        return videoRepository.save()
    }
}
