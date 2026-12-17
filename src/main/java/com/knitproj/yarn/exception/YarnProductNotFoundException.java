package com.knitproj.yarn.exception;

public class YarnProductNotFoundException extends RuntimeException {

    public YarnProductNotFoundException(Long id) {
        super("실 상품을 찾을 수 없습니다. id=" + id);
    }
}
