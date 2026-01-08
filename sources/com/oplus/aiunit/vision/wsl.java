package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mtl;
import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;

/* compiled from: TaskCollector.kt */
/* loaded from: classes9.dex */
public interface wsl {

    /* compiled from: TaskCollector.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ wsl a(wsl wsl, String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Runnable runnable, int i) {
            if ((i & 1) != 0) {
                str = "default";
            }
            if ((i & 2) != 0) {
                threadPriority = ThreadPriority.DEFAULT;
            }
            if ((i & 4) != 0) {
                executePriority = ExecutePriority.DEFAULT;
            }
            if ((i & 8) != 0) {
                strArr = new String[]{i5i.a()};
            }
            return wsl.b(str, threadPriority, executePriority, strArr, runnable);
        }
    }

    mtl.b a(ssl ssl);

    mtl.b b(String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Runnable runnable);
}
