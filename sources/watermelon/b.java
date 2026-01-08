package watermelon;

import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import watermelon.cherry;

/* compiled from: SdkLogger.kt */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f16402a;
    public final cherry b;

    /* compiled from: SdkLogger.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        public static b a(String str) {
            return new b("INTER_SHARE.SDK.".concat(str), new a());
        }
    }

    public b(String str, a aVar) {
        this.f16402a = str;
        this.b = aVar;
    }

    public final void a(String str, cherry.carambola carambola2) {
        if (str == null) {
            str = "empty";
        }
        ((a) this.b).getClass();
        int ordinal = carambola2.ordinal();
        int i = 3;
        if (ordinal != 0) {
            if (ordinal == 1) {
                i = 4;
            } else if (ordinal == 2) {
                i = 5;
            } else if (ordinal == 3) {
                i = 6;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        Log.println(i, this.f16402a, str);
    }
}
