package com.dms.core.common.utility;

import java.util.Collection;
import java.util.stream.Stream;

public class UtilityFunction {
    public static <E> Stream<E> getStream(Collection<E> collection) {
        return collection != null ? collection.stream() : Stream.empty();
    }
}
