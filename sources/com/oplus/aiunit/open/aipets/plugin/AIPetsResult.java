package com.oplus.aiunit.open.aipets.plugin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface AIPetsResult<T> {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int SUCCESS_CODE = 0;

    /* loaded from: classes7.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int SUCCESS_CODE = 0;

        private Companion() {
        }
    }

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static <T> boolean isSuccess(AIPetsResult<T> aIPetsResult) {
            if (aIPetsResult.getError() == 0) {
                return true;
            }
            return false;
        }

        public static <T> T requireData(AIPetsResult<T> aIPetsResult) {
            T data = aIPetsResult.getData();
            Intrinsics.checkNotNull(data);
            return data;
        }
    }

    T getData();

    int getError();

    boolean isSuccess();

    T requireData();
}
