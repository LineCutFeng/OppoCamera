package com.oplusos.sauaar.client;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.StyleRes;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.l8b;
import com.oplus.aiunit.vision.n8b;
import com.oplus.aiunit.vision.z7b;
import com.oplusos.sauaar.dialog.SAUAlertDialog;
import com.oplusos.sauaar.dialog.SauWaitProgressDialog;

/* loaded from: classes4.dex */
public class SauSelfUpdateAgent extends l8b {

    /* loaded from: classes4.dex */
    public static class SauSelfUpdateBuilder extends l8b.a {
        public SauSelfUpdateBuilder(Context context, @StyleRes int i) {
            super(context, i);
        }

        public SauSelfUpdateBuilder(Context context) {
            super(context, 0);
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateAgent build() {
            return new SauSelfUpdateAgent(this);
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setButtonAction(z7b z7b) {
            super.setButtonAction(z7b);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setCheckPackageName(String str) {
            super.setCheckPackageName(str);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setDimAmount(float f) {
            super.setDimAmount(f);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setFlags(int i) {
            super.setFlags(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setIsToCheck(boolean z) {
            super.setIsToCheck(z);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setPopInterval(int i) {
            super.setPopInterval(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        @Deprecated
        public SauSelfUpdateBuilder setTextColorByRID(int i) {
            super.setTextColorByRID(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setTextColorId(int i) {
            super.setTextColorId(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setTitle(String str) {
            super.setTitle(str);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setWindowType(int i) {
            super.setWindowType(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l8b.a
        public SauSelfUpdateBuilder setWindwoToken(IBinder iBinder) {
            super.setWindwoToken(iBinder);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.l8b
    public g8b createSauAlertDialog(Context context) {
        return new SAUAlertDialog(context);
    }

    @Override // com.oplus.aiunit.vision.l8b
    public n8b createSauWaitProgressDialog(Context context) {
        return new SauWaitProgressDialog(context);
    }

    private SauSelfUpdateAgent(SauSelfUpdateBuilder sauSelfUpdateBuilder) {
        super(sauSelfUpdateBuilder);
    }
}
