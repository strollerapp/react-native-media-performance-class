import { TurboModuleRegistry, type TurboModule } from 'react-native';

export interface Spec extends TurboModule {
  getMediaPerformanceClass(): Promise<number>;
  checkIsVulkan11Supported(): boolean;
}

export default TurboModuleRegistry.get<Spec>('MediaPerformanceClass');
