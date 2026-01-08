package org.apache.commons.io.output;

import com.oplus.aiunit.vision.o2i;
import com.oplus.aiunit.vision.qd1;
import com.oplus.aiunit.vision.yle;
import java.util.Objects;
import org.apache.commons.io.function.Uncheck;

/* loaded from: classes3.dex */
final class UncheckedAppendableImpl implements UncheckedAppendable {
    private final Appendable appendable;

    public UncheckedAppendableImpl(Appendable appendable) {
        Objects.requireNonNull(appendable, "appendable");
        this.appendable = appendable;
    }

    @Override // java.lang.Object
    public String toString() {
        return this.appendable.toString();
    }

    @Override // org.apache.commons.io.output.UncheckedAppendable, java.lang.Appendable
    public UncheckedAppendable append(char c) {
        Appendable appendable = this.appendable;
        Objects.requireNonNull(appendable);
        Uncheck.apply(new qd1(appendable), Character.valueOf(c));
        return this;
    }

    @Override // org.apache.commons.io.output.UncheckedAppendable, java.lang.Appendable
    public UncheckedAppendable append(CharSequence charSequence) {
        Appendable appendable = this.appendable;
        Objects.requireNonNull(appendable);
        Uncheck.apply(new o2i(appendable), charSequence);
        return this;
    }

    @Override // org.apache.commons.io.output.UncheckedAppendable, java.lang.Appendable
    public UncheckedAppendable append(CharSequence charSequence, int i, int i2) {
        Appendable appendable = this.appendable;
        Objects.requireNonNull(appendable);
        Uncheck.apply(new yle(appendable), charSequence, Integer.valueOf(i), Integer.valueOf(i2));
        return this;
    }
}
