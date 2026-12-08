package megadudecc.magicmirror.client;

import megadudecc.magicmirror.MagicMirror;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.TrialSpawnerDetectionParticle;

public class MagicMirrorClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ParticleProviderRegistry.getInstance().register(MagicMirror.MAGIC_MIRROR_PARTICLE, TrialSpawnerDetectionParticle.Provider::new);
	}
}