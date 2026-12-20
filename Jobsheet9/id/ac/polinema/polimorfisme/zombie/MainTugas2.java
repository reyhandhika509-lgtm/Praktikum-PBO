package id.ac.polinema.polimorfisme.zombie;

public class MainTugas2 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        Destroyable[] list = {wz, jz, b};

        // Hancurkan semua elemen array sebanyak 4 kali menggunakan Plant
        for (int i = 0; i < 4; i++) {
            for (Destroyable d : list) {
                p.doDestroy(d);
            }
        }

        // Telusuri array. Jika elemen berupa Zombie, cast ke Zombie, panggil heal(), lalu cetak getZombieInfo().
        // Jika elemen berupa Barrier, cast ke Barrier lalu cetak getBarrierInfo().
        for (Destroyable d : list) {
            if (d instanceof Zombie) {
                Zombie z = (Zombie) d;
                z.heal();
                System.out.println(z.getZombieInfo());
            } else if (d instanceof Barrier) {
                Barrier bar = (Barrier) d;
                System.out.println(bar.getBarrierInfo());
            }
        }
    }
}