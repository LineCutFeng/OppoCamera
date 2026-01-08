package org.apache.commons.io.input;

import java.io.Reader;
import java.util.function.IntPredicate;
import org.apache.commons.io.input.CharacterFilterReader;

/* loaded from: classes3.dex */
public class CharacterFilterReader extends AbstractCharacterFilterReader {
    public CharacterFilterReader(Reader reader, int i) {
        super(reader, new IntPredicate(i) { // from class: com.oplus.aiunit.vision.aa3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f1838a;

            {
                this.f1838a = r1;
            }

            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return CharacterFilterReader.c(this.f1838a, i2);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(int i, int i2) {
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public CharacterFilterReader(Reader reader, IntPredicate intPredicate) {
        super(reader, intPredicate);
    }
}
