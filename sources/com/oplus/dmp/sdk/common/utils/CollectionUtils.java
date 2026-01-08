package com.oplus.dmp.sdk.common.utils;

import java.util.Collection;
import java.util.Objects;

/* loaded from: classes5.dex */
public class CollectionUtils {
    public static boolean equals(Collection<?> collection, Collection<?> collection2) {
        if ((!isEmpty(collection) || !isEmpty(collection2)) && !Objects.equals(collection, collection2)) {
            return false;
        }
        return true;
    }

    public static boolean isEmpty(Collection<?> collection) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        return false;
    }
}
