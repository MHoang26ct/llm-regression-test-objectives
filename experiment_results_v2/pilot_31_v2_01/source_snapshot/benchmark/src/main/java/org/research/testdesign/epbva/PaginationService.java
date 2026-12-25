package org.research.testdesign.epbva;

public class PaginationService {
    public static final int DEFAULT_PAGE = 0;
    public static final int DEFAULT_SIZE = 20;
    public static final int MIN_PAGE = 0;
    public static final int MIN_SIZE = 1;
    public static final int MAX_SIZE = 100;

    public record PageConfig(int page, int size) {}

    public PageConfig resolvePagination(Integer page, Integer size) {
        int resolvedPage = (page == null) ? DEFAULT_PAGE : page;
        int resolvedSize = (size == null) ? DEFAULT_SIZE : size;

        if (resolvedPage < MIN_PAGE) {
            throw new IllegalArgumentException("Page index must be >= 0 (rejected: " + resolvedPage + ")");
        }
        if (resolvedSize < MIN_SIZE || resolvedSize > MAX_SIZE) {
            throw new IllegalArgumentException("Page size must be between 1 and 100 (rejected: " + resolvedSize + ")");
        }

        return new PageConfig(resolvedPage, resolvedSize);
    }
}
