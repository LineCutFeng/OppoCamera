package feedbackf;

import com.oplus.aiunit.vision.gg8;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class feedbackb extends Lambda implements Function1<Byte, CharSequence> {
    public static final feedbackb feedbacka = new feedbackb();

    public feedbackb() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Byte b) {
        return gg8.b(new Object[]{Byte.valueOf(b.byteValue())}, 1, "%02x", "format(this, *args)");
    }
}
