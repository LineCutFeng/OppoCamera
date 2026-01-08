package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import java.util.Set;

/* compiled from: ILoadTaskOwner.kt */
/* loaded from: classes9.dex */
public interface yca {

    /* compiled from: ILoadTaskOwner.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static boolean a(yca yca) {
            boolean z;
            Set<String> affinities = yca.getAffinities();
            if (affinities == null || affinities.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            return !z;
        }

        public static boolean b(yca yca) {
            boolean z;
            Set<String> linkages = yca.getLinkages();
            if (linkages == null || linkages.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            return !z;
        }

        public static boolean c(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_PAUSE || yca.getLifeCycleEvent() == Lifecycle.Event.ON_STOP) {
                return true;
            }
            return false;
        }

        public static boolean d(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_RESUME) {
                return true;
            }
            return false;
        }

        public static boolean e(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_DESTROY) {
                return true;
            }
            return false;
        }

        public static boolean f(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_PAUSE) {
                return true;
            }
            return false;
        }

        public static boolean g(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_CREATE || yca.getLifeCycleEvent() == Lifecycle.Event.ON_START) {
                return true;
            }
            return false;
        }

        public static boolean h(yca yca) {
            if (yca.getLifeCycleEvent() == Lifecycle.Event.ON_START) {
                return true;
            }
            return false;
        }
    }

    Set<String> getAffinities();

    String getContainer();

    String getId();

    Lifecycle.Event getLifeCycleEvent();

    Set<String> getLinkages();

    xsl getTaskConfigStrategy();

    boolean isChild();

    boolean isInBackground();

    boolean isInForeground();

    boolean isOnDestroy();

    boolean isOnPause();

    boolean isOnPreload();

    boolean isOnStart();
}
