package com.streamer.stream_some_stuff.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("videos")
@Data
public class Video {

    @Id
    private long id;
    private String title;
    private String filePath;
    private Long fileSize;
    private String mimeType;

    public Video(){}
}
