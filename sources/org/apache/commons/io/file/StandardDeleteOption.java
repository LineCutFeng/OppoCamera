package org.apache.commons.io.file;

import com.oplus.aiunit.vision.u6l;
import java.util.stream.Stream;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public enum StandardDeleteOption implements DeleteOption {
    OVERRIDE_READ_ONLY;

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$overrideReadOnly$0(DeleteOption deleteOption) {
        if (OVERRIDE_READ_ONLY == deleteOption) {
            return true;
        }
        return false;
    }

    public static boolean overrideReadOnly(DeleteOption[] deleteOptionArr) {
        if (IOUtils.length(deleteOptionArr) == 0) {
            return false;
        }
        return Stream.of((Object[]) deleteOptionArr).anyMatch(new u6l());
    }
}
