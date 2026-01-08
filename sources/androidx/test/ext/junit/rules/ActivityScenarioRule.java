package androidx.test.ext.junit.rules;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.test.core.app.ActivityScenario;
import androidx.test.internal.util.Checks;
import com.oplus.aiunit.vision.jm7;

/* loaded from: classes.dex */
public final class ActivityScenarioRule<A extends Activity> extends jm7 {
    @Nullable
    private ActivityScenario<A> scenario;
    private final Supplier<ActivityScenario<A>> scenarioSupplier;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public interface Supplier<T> {
        T get();
    }

    public ActivityScenarioRule(Class<A> cls) {
        this.scenarioSupplier = new Supplier(cls) { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda1
            public /* synthetic */ Class f$0;

            {
                this.f$0 = r1;
            }

            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenarioRule.lambda$new$0(this.f$0);
            }
        };
    }

    @Override // com.oplus.aiunit.vision.jm7
    public void after() {
        this.scenario.close();
    }

    @Override // com.oplus.aiunit.vision.jm7
    public void before() {
        this.scenario = this.scenarioSupplier.get();
    }

    public ActivityScenario<A> getScenario() {
        return (ActivityScenario) Checks.checkNotNull(this.scenario);
    }

    public ActivityScenarioRule(Class<A> cls, @Nullable Bundle bundle) {
        this.scenarioSupplier = new Supplier(cls, bundle) { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda2
            public /* synthetic */ Class f$0;
            public /* synthetic */ Bundle f$1;

            {
                this.f$0 = r1;
                this.f$1 = r2;
            }

            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenarioRule.lambda$new$1(this.f$0, this.f$1);
            }
        };
    }

    public ActivityScenarioRule(Intent intent) {
        this.scenarioSupplier = new Supplier(intent) { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda0
            public /* synthetic */ Intent f$0;

            {
                this.f$0 = r1;
            }

            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenarioRule.lambda$new$2(this.f$0);
            }
        };
    }

    public ActivityScenarioRule(Intent intent, @Nullable Bundle bundle) {
        this.scenarioSupplier = new Supplier(intent, bundle) { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda3
            public /* synthetic */ Intent f$0;
            public /* synthetic */ Bundle f$1;

            {
                this.f$0 = r1;
                this.f$1 = r2;
            }

            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenarioRule.lambda$new$3(this.f$0, this.f$1);
            }
        };
    }
}
