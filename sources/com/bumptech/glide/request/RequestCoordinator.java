package com.bumptech.glide.request;

import com.oplus.aiunit.vision.mui;

/* loaded from: classes5.dex */
public interface RequestCoordinator {

    /* loaded from: classes5.dex */
    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    @Override // com.oplus.aiunit.vision.mui
    boolean a();

    boolean b(mui mui);

    void c(mui mui);

    boolean e(mui mui);

    boolean g(mui mui);

    RequestCoordinator getRoot();

    void h(mui mui);
}
