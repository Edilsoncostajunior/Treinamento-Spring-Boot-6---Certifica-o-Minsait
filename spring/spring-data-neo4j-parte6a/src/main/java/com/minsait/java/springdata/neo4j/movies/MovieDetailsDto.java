package com.minsait.java.springdata.neo4j.movies;

import java.util.List;

public record MovieDetailsDto(String title, List<CastMemberDto> cast) {
}
