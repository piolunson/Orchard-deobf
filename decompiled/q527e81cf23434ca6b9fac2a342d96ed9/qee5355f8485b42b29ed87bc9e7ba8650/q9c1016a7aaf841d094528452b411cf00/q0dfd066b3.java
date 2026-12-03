package q527e81cf23434ca6b9fac2a342d96ed9.qee5355f8485b42b29ed87bc9e7ba8650.q9c1016a7aaf841d094528452b411cf00;

final class q0dfd066b3 extends q0dfd066b4 {
    final q0dfd066b1[] subcoders;
    final q0dfd066b9 decoder;

    q0dfd066b3(q0dfd066b9 var1, int var2, int var3) {
        super(var2, var3);
        this.decoder = var1;
        this.subcoders = new q0dfd066b1[1 << var2 + var3];

        for (int var4 = 0; var4 < this.subcoders.length; var4++) {
            this.subcoders[var4] = new q0dfd066b1(this);
        }
    }

    final void reset() {
        for (q0dfd066b1 var4 : this.subcoders) {
            var4.reset();
        }
    }
}
