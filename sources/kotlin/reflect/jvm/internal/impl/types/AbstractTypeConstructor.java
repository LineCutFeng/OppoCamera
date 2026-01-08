package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* compiled from: AbstractTypeConstructor.kt */
/* loaded from: classes2.dex */
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {
    private final boolean shouldReportCyclicScopeWithCompanionWarning;
    private final NotNullLazyValue<Supertypes> supertypes;

    /* compiled from: AbstractTypeConstructor.kt */
    /* loaded from: classes2.dex */
    public final class ModuleViewTypeConstructor implements TypeConstructor {
        private final KotlinTypeRefiner kotlinTypeRefiner;
        private final Lazy refinedSupertypes$delegate;
        final /* synthetic */ AbstractTypeConstructor this$0;

        public ModuleViewTypeConstructor(AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.this$0 = abstractTypeConstructor;
            this.kotlinTypeRefiner = kotlinTypeRefiner;
            this.refinedSupertypes$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AbstractTypeConstructor$ModuleViewTypeConstructor$refinedSupertypes$2(this, abstractTypeConstructor));
        }

        private final List<KotlinType> getRefinedSupertypes() {
            return (List) this.refinedSupertypes$delegate.getValue();
        }

        public boolean equals(Object obj) {
            return this.this$0.equals(obj);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public KotlinBuiltIns getBuiltIns() {
            KotlinBuiltIns builtIns = this.this$0.getBuiltIns();
            Intrinsics.checkNotNullExpressionValue(builtIns, "getBuiltIns(...)");
            return builtIns;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public ClassifierDescriptor getDeclarationDescriptor() {
            return this.this$0.getDeclarationDescriptor();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> parameters = this.this$0.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return parameters;
        }

        public int hashCode() {
            return this.this$0.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean isDenotable() {
            return this.this$0.isDenotable();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public TypeConstructor refine(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.this$0.refine(kotlinTypeRefiner);
        }

        public String toString() {
            return this.this$0.toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: getSupertypes */
        public List<KotlinType> mo1365getSupertypes() {
            return getRefinedSupertypes();
        }
    }

    /* compiled from: AbstractTypeConstructor.kt */
    /* loaded from: classes2.dex */
    public static final class Supertypes {
        private final Collection<KotlinType> allSupertypes;
        private List<? extends KotlinType> supertypesWithoutCycles = CollectionsKt.listOf(ErrorUtils.INSTANCE.getErrorTypeForLoopInSupertypes());

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Collection<? extends kotlin.reflect.jvm.internal.impl.types.KotlinType> */
        /* JADX WARN: Multi-variable type inference failed */
        public Supertypes(Collection<? extends KotlinType> collection) {
            Intrinsics.checkNotNullParameter(collection, "allSupertypes");
            this.allSupertypes = collection;
        }

        public final Collection<KotlinType> getAllSupertypes() {
            return this.allSupertypes;
        }

        /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.List<? extends kotlin.reflect.jvm.internal.impl.types.KotlinType>, java.util.List<kotlin.reflect.jvm.internal.impl.types.KotlinType> */
        public final List<KotlinType> getSupertypesWithoutCycles() {
            return this.supertypesWithoutCycles;
        }

        public final void setSupertypesWithoutCycles(List<? extends KotlinType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.supertypesWithoutCycles = list;
        }
    }

    public AbstractTypeConstructor(StorageManager storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.supertypes = storageManager.createLazyValueWithPostCompute(new Function0<Supertypes>(this) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$1
            final /* synthetic */ AbstractTypeConstructor this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final AbstractTypeConstructor.Supertypes invoke() {
                return new AbstractTypeConstructor.Supertypes(this.this$0.computeSupertypes());
            }
        }, AbstractTypeConstructor$supertypes$2.INSTANCE, new Function1<Supertypes, Unit>(this) { // from class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3
            final /* synthetic */ AbstractTypeConstructor this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractTypeConstructor.Supertypes supertypes) {
                invoke(supertypes);
                return Unit.INSTANCE;
            }

            public final void invoke(AbstractTypeConstructor.Supertypes supertypes) {
                Intrinsics.checkNotNullParameter(supertypes, "supertypes");
                List findLoopsInSupertypesAndDisconnect = this.this$0.getSupertypeLoopChecker().findLoopsInSupertypesAndDisconnect(this.this$0, supertypes.getAllSupertypes(), 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001f: INVOKE  (r0v3 'findLoopsInSupertypesAndDisconnect' java.util.Collection<kotlin.reflect.jvm.internal.impl.types.KotlinType>) = 
                      (wrap: kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker : 0x0007: INVOKE  (r0v2 kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker A[REMOVE]) = 
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor : 0x0005: IGET  (r0v1 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor A[REMOVE]) = (r7v0 'this' kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3 A[IMMUTABLE_TYPE, THIS]) kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.this$0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor)
                     type: VIRTUAL call: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.getSupertypeLoopChecker():kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker)
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor : 0x000b: IGET  (r1v0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor A[REMOVE]) = (r7v0 'this' kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3 A[IMMUTABLE_TYPE, THIS]) kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.this$0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor)
                      (wrap: java.util.Collection<kotlin.reflect.jvm.internal.impl.types.KotlinType> : 0x000d: INVOKE  (r2v0 java.util.Collection<kotlin.reflect.jvm.internal.impl.types.KotlinType> A[REMOVE]) = (r8v0 'supertypes' kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$Supertypes) type: VIRTUAL call: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.Supertypes.getAllSupertypes():java.util.Collection)
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1 : 0x0015: CONSTRUCTOR  (r3v0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1 A[REMOVE]) = 
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor : 0x0013: IGET  (r4v0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor A[REMOVE]) = (r7v0 'this' kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3 A[IMMUTABLE_TYPE, THIS]) kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.this$0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor)
                     call: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1.<init>(kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor):void type: CONSTRUCTOR)
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2 : 0x001c: CONSTRUCTOR  (r4v1 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2 A[REMOVE]) = 
                      (wrap: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor : 0x001a: IGET  (r5v0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor A[REMOVE]) = (r7v0 'this' kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3 A[IMMUTABLE_TYPE, THIS]) kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.this$0 kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor)
                     call: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2.<init>(kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor):void type: CONSTRUCTOR)
                     type: INTERFACE call: kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker.findLoopsInSupertypesAndDisconnect(kotlin.reflect.jvm.internal.impl.types.TypeConstructor, java.util.Collection, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):java.util.Collection in method: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.invoke(kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$Supertypes):void, file: classes2.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    java.lang.String r0 = "supertypes"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r0 = r7.this$0
                    kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker r0 = r0.getSupertypeLoopChecker()
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r1 = r7.this$0
                    java.util.Collection r2 = r8.getAllSupertypes()
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1 r3 = new kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$1
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r4 = r7.this$0
                    r3.<init>(r4)
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2 r4 = new kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$resultWithoutCycles$2
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r5 = r7.this$0
                    r4.<init>(r5)
                    java.util.Collection r0 = r0.findLoopsInSupertypesAndDisconnect(r1, r2, r3, r4)
                    boolean r1 = r0.isEmpty()
                    r2 = 0
                    if (r1 == 0) goto L_0x0040
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r0 = r7.this$0
                    kotlin.reflect.jvm.internal.impl.types.KotlinType r0 = r0.defaultSupertypeIfEmpty()
                    if (r0 == 0) goto L_0x0037
                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                    goto L_0x0038
                L_0x0037:
                    r0 = r2
                L_0x0038:
                    if (r0 != 0) goto L_0x003e
                    java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                L_0x003e:
                    java.util.Collection r0 = (java.util.Collection) r0
                L_0x0040:
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r1 = r7.this$0
                    boolean r1 = r1.getShouldReportCyclicScopeWithCompanionWarning()
                    if (r1 == 0) goto L_0x005f
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r1 = r7.this$0
                    kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker r1 = r1.getSupertypeLoopChecker()
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r3 = r7.this$0
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$2 r4 = new kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$2
                    r4.<init>(r3)
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$3 r5 = new kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3$3
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r6 = r7.this$0
                    r5.<init>(r6)
                    r1.findLoopsInSupertypesAndDisconnect(r3, r0, r4, r5)
                L_0x005f:
                    kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor r7 = r7.this$0
                    boolean r1 = r0 instanceof java.util.List
                    if (r1 == 0) goto L_0x0068
                    r2 = r0
                    java.util.List r2 = (java.util.List) r2
                L_0x0068:
                    if (r2 != 0) goto L_0x0070
                    java.lang.Iterable r0 = (java.lang.Iterable) r0
                    java.util.List r2 = kotlin.collections.CollectionsKt.toList(r0)
                L_0x0070:
                    java.util.List r7 = r7.processSupertypesWithoutCycles(r2)
                    r8.setSupertypesWithoutCycles(r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$supertypes$3.invoke(kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$Supertypes):void");
            }
        });
    }

    /* access modifiers changed from: private */
    public final Collection<KotlinType> computeNeighbours(TypeConstructor typeConstructor, boolean z) {
        AbstractTypeConstructor abstractTypeConstructor;
        List plus;
        if (typeConstructor instanceof AbstractTypeConstructor) {
            abstractTypeConstructor = (AbstractTypeConstructor) typeConstructor;
        } else {
            abstractTypeConstructor = null;
        }
        if (abstractTypeConstructor != null && (plus = CollectionsKt.plus((Collection) abstractTypeConstructor.supertypes.invoke().getAllSupertypes(), (Iterable) abstractTypeConstructor.getAdditionalNeighboursInSupertypeGraph(z))) != null) {
            return plus;
        }
        Collection<KotlinType> supertypes = typeConstructor.mo1365getSupertypes();
        Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
        return supertypes;
    }

    public abstract Collection<KotlinType> computeSupertypes();

    public KotlinType defaultSupertypeIfEmpty() {
        return null;
    }

    public Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(boolean z) {
        return CollectionsKt.emptyList();
    }

    public boolean getShouldReportCyclicScopeWithCompanionWarning() {
        return this.shouldReportCyclicScopeWithCompanionWarning;
    }

    public abstract SupertypeLoopChecker getSupertypeLoopChecker();

    public List<KotlinType> processSupertypesWithoutCycles(List<KotlinType> list) {
        Intrinsics.checkNotNullParameter(list, "supertypes");
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public TypeConstructor refine(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new ModuleViewTypeConstructor(this, kotlinTypeRefiner);
    }

    public void reportScopesLoopError(KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
    }

    public void reportSupertypeLoopError(KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: getSupertypes */
    public List<KotlinType> mo1365getSupertypes() {
        return this.supertypes.invoke().getSupertypesWithoutCycles();
    }
}
