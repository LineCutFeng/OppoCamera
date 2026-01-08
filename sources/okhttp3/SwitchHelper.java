package okhttp3;

/* loaded from: classes3.dex */
public class SwitchHelper {
    private static volatile boolean genericRequestId = false;

    public static boolean isGenericRequestId() {
        return genericRequestId;
    }

    public static void setGenericRequestId(boolean z) {
        genericRequestId = z;
    }
}
