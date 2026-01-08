package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* compiled from: AbstractSignatureParts.kt */
@SourceDebugExtension({"SMAP\nAbstractSignatureParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1#2:229\n1#2:252\n1#2:275\n766#3:230\n857#3,2:231\n1726#3,3:233\n1747#3,3:236\n1747#3,3:239\n1603#3,9:242\n1855#3:251\n1856#3:253\n1612#3:254\n1726#3,3:255\n1549#3:258\n1620#3,3:259\n1747#3,3:262\n1603#3,9:265\n1855#3:274\n1856#3:276\n1612#3:277\n1855#3,2:278\n*S KotlinDebug\n*F\n+ 1 AbstractSignatureParts.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/AbstractSignatureParts\n*L\n156#1:252\n182#1:275\n89#1:230\n89#1:231,2\n153#1:233,3\n155#1:236,3\n156#1:239,3\n156#1:242,9\n156#1:251\n156#1:253\n156#1:254\n159#1:255,3\n169#1:258\n169#1:259,3\n177#1:262,3\n182#1:265,9\n182#1:274\n182#1:276\n182#1:277\n195#1:278,2\n*E\n"})
/* loaded from: classes12.dex */
public abstract class AbstractSignatureParts<TAnnotation> {

    /* compiled from: AbstractSignatureParts.kt */
    /* loaded from: classes12.dex */
    public static final class TypeAndDefaultQualifiers {
        private final JavaTypeQualifiersByElementType defaultQualifiers;
        private final KotlinTypeMarker type;
        private final TypeParameterMarker typeParameterForArgument;

        public TypeAndDefaultQualifiers(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType, TypeParameterMarker typeParameterMarker) {
            this.type = kotlinTypeMarker;
            this.defaultQualifiers = javaTypeQualifiersByElementType;
            this.typeParameterForArgument = typeParameterMarker;
        }

        public final JavaTypeQualifiersByElementType getDefaultQualifiers() {
            return this.defaultQualifiers;
        }

        public final KotlinTypeMarker getType() {
            return this.type;
        }

        public final TypeParameterMarker getTypeParameterForArgument() {
            return this.typeParameterForArgument;
        }
    }

    /* access modifiers changed from: private */
    public final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(KotlinTypeMarker kotlinTypeMarker, JavaTypeQualifiersByElementType javaTypeQualifiersByElementType) {
        return getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(javaTypeQualifiersByElementType, getAnnotations(kotlinTypeMarker));
    }

    private final JavaTypeQualifiers extractQualifiers(KotlinTypeMarker kotlinTypeMarker) {
        NullabilityQualifier nullabilityQualifier;
        boolean z;
        NullabilityQualifier nullabilityQualifier2 = getNullabilityQualifier(kotlinTypeMarker);
        MutabilityQualifier mutabilityQualifier = null;
        if (nullabilityQualifier2 == null) {
            KotlinTypeMarker enhancedForWarnings = getEnhancedForWarnings(kotlinTypeMarker);
            if (enhancedForWarnings != null) {
                nullabilityQualifier = getNullabilityQualifier(enhancedForWarnings);
            } else {
                nullabilityQualifier = null;
            }
        } else {
            nullabilityQualifier = nullabilityQualifier2;
        }
        TypeSystemContext typeSystem = getTypeSystem();
        JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
        if (javaToKotlinClassMap.isReadOnly(getFqNameUnsafe(typeSystem.lowerBoundIfFlexible(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.READ_ONLY;
        } else if (javaToKotlinClassMap.isMutable(getFqNameUnsafe(typeSystem.upperBoundIfFlexible(kotlinTypeMarker)))) {
            mutabilityQualifier = MutabilityQualifier.MUTABLE;
        }
        boolean z2 = false;
        if (getTypeSystem().isDefinitelyNotNullType(kotlinTypeMarker) || isNotNullTypeParameterCompat(kotlinTypeMarker)) {
            z = true;
        } else {
            z = false;
        }
        if (nullabilityQualifier != nullabilityQualifier2) {
            z2 = true;
        }
        return new JavaTypeQualifiers(nullabilityQualifier, mutabilityQualifier, z, z2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0130, code lost:
        if (r0 != false) goto L_0x0135;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x015a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers extractQualifiersFromAnnotations(kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.TypeAndDefaultQualifiers r12) {
        /*
        // Method dump skipped, instructions count: 364
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.extractQualifiersFromAnnotations(kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers):kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers");
    }

    private final <T> void flattenTree(T t, List<T> list, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        list.add(t);
        Iterable<T> iterable = (Iterable) function1.invoke(t);
        if (iterable != null) {
            for (T t2 : iterable) {
                flattenTree(t2, list, function1);
            }
        }
    }

    private final NullabilityQualifierWithMigrationStatus getBoundsNullability(TypeParameterMarker typeParameterMarker) {
        boolean z;
        boolean z2;
        List<KotlinTypeMarker> list;
        boolean z3;
        NullabilityQualifier nullabilityQualifier;
        boolean z4;
        boolean z5;
        boolean z6;
        TypeSystemContext typeSystem = getTypeSystem();
        if (!isFromJava(typeParameterMarker)) {
            return null;
        }
        List<KotlinTypeMarker> upperBounds = typeSystem.getUpperBounds(typeParameterMarker);
        List<KotlinTypeMarker> list2 = upperBounds;
        boolean z7 = list2 instanceof Collection;
        boolean z8 = false;
        if (!z7 || !list2.isEmpty()) {
            for (KotlinTypeMarker kotlinTypeMarker : list2) {
                if (!typeSystem.isError(kotlinTypeMarker)) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        if (z) {
            return null;
        }
        if (!z7 || !list2.isEmpty()) {
            for (KotlinTypeMarker kotlinTypeMarker2 : list2) {
                if (getNullabilityQualifier(kotlinTypeMarker2) != null) {
                    z6 = true;
                    continue;
                } else {
                    z6 = false;
                    continue;
                }
                if (z6) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z2) {
            list = upperBounds;
        } else {
            if (!z7 || !list2.isEmpty()) {
                for (KotlinTypeMarker kotlinTypeMarker3 : list2) {
                    if (getEnhancedForWarnings(kotlinTypeMarker3) != null) {
                        z5 = true;
                        continue;
                    } else {
                        z5 = false;
                        continue;
                    }
                    if (z5) {
                        z4 = true;
                        break;
                    }
                }
            }
            z4 = false;
            if (!z4) {
                return null;
            }
            list = new ArrayList<>();
            for (KotlinTypeMarker kotlinTypeMarker4 : list2) {
                KotlinTypeMarker enhancedForWarnings = getEnhancedForWarnings(kotlinTypeMarker4);
                if (enhancedForWarnings != null) {
                    list.add(enhancedForWarnings);
                }
            }
        }
        List<KotlinTypeMarker> list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (KotlinTypeMarker kotlinTypeMarker5 : list3) {
                if (!typeSystem.isNullableType(kotlinTypeMarker5)) {
                    z3 = false;
                    break;
                }
            }
        }
        z3 = true;
        if (z3) {
            nullabilityQualifier = NullabilityQualifier.NULLABLE;
        } else {
            nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        }
        if (list != upperBounds) {
            z8 = true;
        }
        return new NullabilityQualifierWithMigrationStatus(nullabilityQualifier, z8);
    }

    private final NullabilityQualifier getNullabilityQualifier(KotlinTypeMarker kotlinTypeMarker) {
        TypeSystemContext typeSystem = getTypeSystem();
        if (typeSystem.isMarkedNullable(typeSystem.lowerBoundIfFlexible(kotlinTypeMarker))) {
            return NullabilityQualifier.NULLABLE;
        }
        if (!typeSystem.isMarkedNullable(typeSystem.upperBoundIfFlexible(kotlinTypeMarker))) {
            return NullabilityQualifier.NOT_NULL;
        }
        return null;
    }

    private final NullabilityQualifierWithMigrationStatus mostSpecific(NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus, NullabilityQualifierWithMigrationStatus nullabilityQualifierWithMigrationStatus2) {
        if (nullabilityQualifierWithMigrationStatus == null) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus2 == null) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.isForWarningOnly() && !nullabilityQualifierWithMigrationStatus2.isForWarningOnly()) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (!nullabilityQualifierWithMigrationStatus.isForWarningOnly() && nullabilityQualifierWithMigrationStatus2.isForWarningOnly()) {
            return nullabilityQualifierWithMigrationStatus;
        }
        if (nullabilityQualifierWithMigrationStatus.getQualifier().compareTo(nullabilityQualifierWithMigrationStatus2.getQualifier()) < 0) {
            return nullabilityQualifierWithMigrationStatus2;
        }
        if (nullabilityQualifierWithMigrationStatus.getQualifier().compareTo(nullabilityQualifierWithMigrationStatus2.getQualifier()) > 0) {
            return nullabilityQualifierWithMigrationStatus;
        }
        return nullabilityQualifierWithMigrationStatus2;
    }

    /* JADX DEBUG: Type inference failed for r4v1. Raw type applied. Possible types: java.util.List<T>, java.util.List<kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers> */
    private final List<TypeAndDefaultQualifiers> toIndexed(KotlinTypeMarker kotlinTypeMarker) {
        return flattenTree(new TypeAndDefaultQualifiers(kotlinTypeMarker, extractAndMergeDefaultQualifiers(kotlinTypeMarker, getContainerDefaultTypeQualifiers()), null), new Function1<TypeAndDefaultQualifiers, Iterable<? extends TypeAndDefaultQualifiers>>(this, getTypeSystem()) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$toIndexed$1$1
            final /* synthetic */ TypeSystemContext $this_with;
            final /* synthetic */ AbstractSignatureParts<TAnnotation> this$0;

            {
                this.this$0 = r1;
                this.$this_with = r2;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
                if (r9.$this_with.isRawType(r0) == true) goto L_0x001f;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Iterable<kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.TypeAndDefaultQualifiers> invoke(kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.TypeAndDefaultQualifiers r10) {
                /*
                    r9 = this;
                    java.lang.String r0 = "it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts<TAnnotation> r0 = r9.this$0
                    boolean r0 = r0.getSkipRawTypeArguments()
                    r1 = 0
                    if (r0 == 0) goto L_0x0022
                    kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r0 = r10.getType()
                    if (r0 == 0) goto L_0x001e
                    kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r2 = r9.$this_with
                    boolean r0 = r2.isRawType(r0)
                    r2 = 1
                    if (r0 != r2) goto L_0x001e
                    goto L_0x001f
                L_0x001e:
                    r2 = 0
                L_0x001f:
                    if (r2 == 0) goto L_0x0022
                    return r1
                L_0x0022:
                    kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r0 = r10.getType()
                    if (r0 == 0) goto L_0x00a2
                    kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r2 = r9.$this_with
                    kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker r0 = r2.typeConstructor(r0)
                    if (r0 == 0) goto L_0x00a2
                    kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r2 = r9.$this_with
                    java.util.List r0 = r2.getParameters(r0)
                    if (r0 == 0) goto L_0x00a2
                    java.lang.Iterable r0 = (java.lang.Iterable) r0
                    kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r2 = r9.$this_with
                    kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r3 = r10.getType()
                    java.util.List r2 = r2.getArguments(r3)
                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                    kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext r3 = r9.$this_with
                    kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts<TAnnotation> r9 = r9.this$0
                    java.util.Iterator r4 = r0.iterator()
                    java.util.Iterator r5 = r2.iterator()
                    java.util.ArrayList r6 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.h(r0)
                    int r2 = kotlin.collections.CollectionsKt.h(r2)
                    int r0 = java.lang.Math.min(r0, r2)
                    r6.<init>(r0)
                L_0x0063:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto L_0x00a1
                    boolean r0 = r5.hasNext()
                    if (r0 == 0) goto L_0x00a1
                    java.lang.Object r0 = r4.next()
                    java.lang.Object r2 = r5.next()
                    kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker r2 = (kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker) r2
                    kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker r0 = (kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker) r0
                    boolean r7 = r3.isStarProjection(r2)
                    if (r7 == 0) goto L_0x008b
                    kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers r2 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers
                    kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType r7 = r10.getDefaultQualifiers()
                    r2.<init>(r1, r7, r0)
                    goto L_0x009d
                L_0x008b:
                    kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r2 = r3.getType(r2)
                    kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers r7 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers
                    kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType r8 = r10.getDefaultQualifiers()
                    kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType r8 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.access$extractAndMergeDefaultQualifiers(r9, r2, r8)
                    r7.<init>(r2, r8, r0)
                    r2 = r7
                L_0x009d:
                    r6.add(r2)
                    goto L_0x0063
                L_0x00a1:
                    r1 = r6
                L_0x00a2:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$toIndexed$1$1.invoke(kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers):java.lang.Iterable");
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
        if (r10 != false) goto L_0x006a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers> computeIndexedQualifiers(kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r10, java.lang.Iterable<? extends kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker> r11, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementInfo r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "overrides"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List r0 = r9.toIndexed(r10)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.h(r11)
            r1.<init>(r2)
            java.util.Iterator r2 = r11.iterator()
        L_0x001b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x002f
            java.lang.Object r3 = r2.next()
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r3 = (kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker) r3
            java.util.List r3 = r9.toIndexed(r3)
            r1.add(r3)
            goto L_0x001b
        L_0x002f:
            boolean r2 = r9.getForceOnlyHeadTypeConstructor()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x006a
            boolean r2 = r9.isCovariant()
            if (r2 == 0) goto L_0x0068
            boolean r2 = r11 instanceof java.util.Collection
            if (r2 == 0) goto L_0x004b
            r2 = r11
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x004b
            goto L_0x0064
        L_0x004b:
            java.util.Iterator r11 = r11.iterator()
        L_0x004f:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L_0x0064
            java.lang.Object r2 = r11.next()
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r2 = (kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker) r2
            boolean r2 = r9.isEqual(r10, r2)
            r2 = r2 ^ r3
            if (r2 == 0) goto L_0x004f
            r10 = r3
            goto L_0x0065
        L_0x0064:
            r10 = r4
        L_0x0065:
            if (r10 == 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r10 = r4
            goto L_0x006b
        L_0x006a:
            r10 = r3
        L_0x006b:
            if (r10 == 0) goto L_0x006f
            r10 = r3
            goto L_0x0073
        L_0x006f:
            int r10 = r0.size()
        L_0x0073:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers[] r11 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers[r10]
            r2 = r4
        L_0x0076:
            if (r2 >= r10) goto L_0x00d0
            java.lang.Object r5 = r0.get(r2)
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers r5 = (kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.TypeAndDefaultQualifiers) r5
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers r5 = r9.extractQualifiersFromAnnotations(r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r1.iterator()
        L_0x008b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00b1
            java.lang.Object r8 = r7.next()
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r8 = kotlin.collections.CollectionsKt.getOrNull(r8, r2)
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$TypeAndDefaultQualifiers r8 = (kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.TypeAndDefaultQualifiers) r8
            if (r8 == 0) goto L_0x00aa
            kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker r8 = r8.getType()
            if (r8 == 0) goto L_0x00aa
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers r8 = r9.extractQualifiers(r8)
            goto L_0x00ab
        L_0x00aa:
            r8 = 0
        L_0x00ab:
            if (r8 == 0) goto L_0x008b
            r6.add(r8)
            goto L_0x008b
        L_0x00b1:
            if (r2 != 0) goto L_0x00bb
            boolean r7 = r9.isCovariant()
            if (r7 == 0) goto L_0x00bb
            r7 = r3
            goto L_0x00bc
        L_0x00bb:
            r7 = r4
        L_0x00bc:
            if (r2 != 0) goto L_0x00c6
            boolean r8 = r9.getContainerIsVarargParameter()
            if (r8 == 0) goto L_0x00c6
            r8 = r3
            goto L_0x00c7
        L_0x00c6:
            r8 = r4
        L_0x00c7:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeQualifiers r5 = kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementUtilsKt.computeQualifiersForOverride(r5, r6, r7, r8, r13)
            r11[r2] = r5
            int r2 = r2 + 1
            goto L_0x0076
        L_0x00d0:
            kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$computeIndexedQualifiers$1 r9 = new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts$computeIndexedQualifiers$1
            r9.<init>(r12, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.AbstractSignatureParts.computeIndexedQualifiers(kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker, java.lang.Iterable, kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementInfo, boolean):kotlin.jvm.functions.Function1");
    }

    public abstract boolean forceWarning(TAnnotation tannotation, KotlinTypeMarker kotlinTypeMarker);

    public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> getAnnotationTypeQualifierResolver();

    public abstract Iterable<TAnnotation> getAnnotations(KotlinTypeMarker kotlinTypeMarker);

    public abstract Iterable<TAnnotation> getContainerAnnotations();

    public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();

    public abstract JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers();

    public abstract boolean getContainerIsVarargParameter();

    public abstract boolean getEnableImprovementsInStrictMode();

    public abstract KotlinTypeMarker getEnhancedForWarnings(KotlinTypeMarker kotlinTypeMarker);

    public boolean getForceOnlyHeadTypeConstructor() {
        return false;
    }

    public abstract FqNameUnsafe getFqNameUnsafe(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean getSkipRawTypeArguments();

    public abstract TypeSystemContext getTypeSystem();

    public abstract boolean isArrayOrPrimitiveArray(KotlinTypeMarker kotlinTypeMarker);

    public abstract boolean isCovariant();

    public abstract boolean isEqual(KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2);

    public abstract boolean isFromJava(TypeParameterMarker typeParameterMarker);

    public boolean isNotNullTypeParameterCompat(KotlinTypeMarker kotlinTypeMarker) {
        Intrinsics.checkNotNullParameter(kotlinTypeMarker, "<this>");
        return false;
    }

    private final <T> List<T> flattenTree(T t, Function1<? super T, ? extends Iterable<? extends T>> function1) {
        ArrayList arrayList = new ArrayList(1);
        flattenTree(t, arrayList, function1);
        return arrayList;
    }
}
