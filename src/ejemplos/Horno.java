package ejemplos;

public class Horno {
		private int masas;
		private int tamanno;
		public Horno(int tamanno) {
			this.tamanno = tamanno;
			masas = 0;
		}
		public synchronized int hornear() {
			while(masas < tamanno)
				try {
					wait();
				} catch(InterruptedException e) {}
			masas-=tamanno;
			notifyAll(); 
			return tamanno;
		}
		public synchronized void meterMasa() {
			while(masas>=tamanno)
				try {
					wait();
				} catch(InterruptedException e) {}
			masas++;
			notifyAll(); 
		}
}
