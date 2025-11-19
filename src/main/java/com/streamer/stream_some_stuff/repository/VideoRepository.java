package com.streamer.stream_some_stuff.repository;

import com.streamer.stream_some_stuff.entities.Video;
import org.reactivestreams.Publisher;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class VideoRepository implements ReactiveCrudRepository<Video, Long> {
    @Override
    public <S extends Video> Mono<S> save(S entity) {
        return null;
    }

    @Override
    public <S extends Video> Flux<S> saveAll(Iterable<S> entities) {
        return null;
    }

    @Override
    public <S extends Video> Flux<S> saveAll(Publisher<S> entityStream) {
        return null;
    }

    @Override
    public Mono<Video> findById(Long aLong) {
        return null;
    }

    @Override
    public Mono<Video> findById(Publisher<Long> id) {
        return null;
    }

    @Override
    public Mono<Boolean> existsById(Long aLong) {
        return null;
    }

    @Override
    public Mono<Boolean> existsById(Publisher<Long> id) {
        return null;
    }

    @Override
    public Flux<Video> findAll() {
        return null;
    }

    @Override
    public Flux<Video> findAllById(Iterable<Long> longs) {
        return null;
    }

    @Override
    public Flux<Video> findAllById(Publisher<Long> idStream) {
        return null;
    }

    @Override
    public Mono<Long> count() {
        return null;
    }

    @Override
    public Mono<Void> deleteById(Long aLong) {
        return null;
    }

    @Override
    public Mono<Void> deleteById(Publisher<Long> id) {
        return null;
    }

    @Override
    public Mono<Void> delete(Video entity) {
        return null;
    }

    @Override
    public Mono<Void> deleteAllById(Iterable<? extends Long> longs) {
        return null;
    }

    @Override
    public Mono<Void> deleteAll(Iterable<? extends Video> entities) {
        return null;
    }

    @Override
    public Mono<Void> deleteAll(Publisher<? extends Video> entityStream) {
        return null;
    }

    @Override
    public Mono<Void> deleteAll() {
        return null;
    }
}
