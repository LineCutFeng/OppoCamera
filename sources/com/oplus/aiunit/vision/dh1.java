package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.effect.a;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvEffectInfo.kt */
@SourceDebugExtension({"SMAP\nAvEffectInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvEffectInfo.kt\ncom/oplus/gallery/framework/editingability/effect/AvEffectInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1855#2,2:123\n1855#2,2:126\n1#3:125\n*S KotlinDebug\n*F\n+ 1 AvEffectInfo.kt\ncom/oplus/gallery/framework/editingability/effect/AvEffectInfo\n*L\n52#1:123,2\n113#1:126,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dh1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final AvEffect f3265a;
    public final rg1 b;

    public dh1(AvEffect avEffect, rg1 rg1) {
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        Intrinsics.checkNotNullParameter(rg1, "algoManager");
        this.f3265a = avEffect;
        this.b = rg1;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.effect.a
    public final <T> ArrayList<ArrayList<T>> a(List<AvEffect.n> list) {
        ArrayList<ArrayList<T>> a2 = k90.a(list, "argumentList");
        for (AvEffect.n nVar : list) {
            a2.add(b(nVar));
        }
        return a2;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.effect.a
    public final AvEffect c() {
        return this.f3265a;
    }

    @Override // com.oplus.gallery.framework.abilities.editing.effect.a
    public final ArrayList d() {
        AvEffect.ArgumentType argumentType;
        y3a y3a = this.b.b.get(this.f3265a);
        if (y3a != null) {
            ArrayList arrayList = new ArrayList();
            for (aia aia : y3a.getParameters()) {
                String a2 = aia.a();
                int hashCode = a2.hashCode();
                if (hashCode == -1370162584) {
                    if (a2.equals("L/java/lang/String")) {
                        argumentType = AvEffect.ArgumentType.STRING;
                        f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                        arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                    }
                    argumentType = AvEffect.ArgumentType.UNKNOWN;
                    f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                    arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                } else if (hashCode == 70) {
                    if (a2.equals(Const.IPU_FILTER_RANG_TYPE_DEFAULT)) {
                        argumentType = AvEffect.ArgumentType.FLOAT;
                        f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                        arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                    }
                    argumentType = AvEffect.ArgumentType.UNKNOWN;
                    f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                    arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                } else if (hashCode != 73) {
                    if (hashCode == 90 && a2.equals("Z")) {
                        argumentType = AvEffect.ArgumentType.BOOL;
                        f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                        arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                    }
                    argumentType = AvEffect.ArgumentType.UNKNOWN;
                    f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                    arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                } else {
                    if (a2.equals("I")) {
                        argumentType = AvEffect.ArgumentType.INT;
                        f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                        arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                    }
                    argumentType = AvEffect.ArgumentType.UNKNOWN;
                    f96.a(kg8.f6299a, "AvEffectInfo", new ch1(aia, argumentType));
                    arrayList.add(new AvEffect.n(aia.getIdentifier(), aia.getIdentifier(), argumentType, aia.getExtras()));
                }
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Effect requires new registration and installation");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.util.ArrayList<T> */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final <T> ArrayList<T> b(AvEffect.n nVar) {
        T t;
        Intrinsics.checkNotNullParameter(nVar, "argument");
        y3a y3a = this.b.b.get(this.f3265a);
        if (y3a != null) {
            Iterator<T> it = y3a.getParameters().iterator();
            while (true) {
                if (!it.hasNext()) {
                    t = null;
                    break;
                }
                t = it.next();
                if (Intrinsics.areEqual(((aia) t).getIdentifier(), nVar.b)) {
                    break;
                }
            }
            aia aia = (aia) t;
            if (aia == null) {
                throw new IllegalArgumentException("There is no option for identifier == argument handle in parameters");
            } else if (aia.isDiscrete()) {
                List<T> discreteValues = ((m8a) aia).getDiscreteValues();
                Intrinsics.checkNotNull(discreteValues, "null cannot be cast to non-null type java.util.ArrayList<T of com.oplus.gallery.framework.editingability.effect.AvEffectInfo.queryArgumentValueRange>{ kotlin.collections.TypeAliasesKt.ArrayList<T of com.oplus.gallery.framework.editingability.effect.AvEffectInfo.queryArgumentValueRange> }");
                return (ArrayList) discreteValues;
            } else {
                r7a r7a = (r7a) aia;
                ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
                arrayList.add(r7a.getMin());
                arrayList.add(r7a.getMax());
                arrayList.add(aia.getDefaultValue());
                return arrayList;
            }
        } else {
            throw new IllegalArgumentException("Effect requires new registration and installation");
        }
    }
}
