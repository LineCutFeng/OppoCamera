package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.zm7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TransitionValues {
    public View view;
    public final Map<String, Object> values = new HashMap();
    final ArrayList<Transition> mTargetedTransitions = new ArrayList<>();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        if (this.view != transitionValues.view || !this.values.equals(transitionValues.values)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.values.hashCode() + (this.view.hashCode() * 31);
    }

    public String toString() {
        StringBuilder b = zm7.b("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        b.append(this.view);
        b.append("\n");
        String a2 = eq.a(b.toString(), "    values:");
        for (String str : this.values.keySet()) {
            a2 = a2 + "    " + str + ": " + this.values.get(str) + "\n";
        }
        return a2;
    }

    public TransitionValues(@NonNull View view) {
        this.view = view;
    }
}
