package org.junit.internal;

import com.oplus.aiunit.vision.bvj;
import com.oplus.aiunit.vision.cel;
import com.oplus.aiunit.vision.nyj;
import com.oplus.aiunit.vision.oyj;
import com.oplus.aiunit.vision.pd5;
import com.oplus.aiunit.vision.ybc;
import java.io.ObjectOutputStream;

/* loaded from: classes3.dex */
public class AssumptionViolatedException extends RuntimeException implements bvj {
    private static final long serialVersionUID = 2;
    private final String fAssumption;
    private final ybc<?> fMatcher;
    private final Object fValue;
    private final boolean fValueMatcher;

    @Deprecated
    public AssumptionViolatedException(String str, boolean z, Object obj, ybc<?> ybc) {
        this.fAssumption = str;
        this.fValue = obj;
        this.fMatcher = ybc;
        this.fValueMatcher = z;
        if (obj instanceof Throwable) {
            initCause((Throwable) obj);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("fAssumption", this.fAssumption);
        putFields.put("fValueMatcher", this.fValueMatcher);
        putFields.put("fMatcher", nyj.asSerializableMatcher(this.fMatcher));
        putFields.put("fValue", oyj.asSerializableValue(this.fValue));
        objectOutputStream.writeFields();
    }

    @Override // com.oplus.aiunit.vision.bvj
    public void describeTo(pd5 pd5) {
        String str = this.fAssumption;
        if (str != null) {
            ((cel) pd5).b(str);
        }
        if (this.fValueMatcher) {
            if (this.fAssumption != null) {
                ((cel) pd5).b(": ");
            }
            cel cel = (cel) pd5;
            cel.b("got: ");
            cel.c(this.fValue);
            if (this.fMatcher != null) {
                cel.b(", expected: ");
                this.fMatcher.describeTo(cel);
            }
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return cel.f(this);
    }

    @Deprecated
    public AssumptionViolatedException(Object obj, ybc<?> ybc) {
        this(null, true, obj, ybc);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Object obj, ybc<?> ybc) {
        this(str, true, obj, ybc);
    }

    @Deprecated
    public AssumptionViolatedException(String str) {
        this(str, false, null, null);
    }

    @Deprecated
    public AssumptionViolatedException(String str, Throwable th) {
        this(str, false, null, null);
        initCause(th);
    }
}
