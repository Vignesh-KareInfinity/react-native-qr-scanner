import QrScanner from './NativeQrScanner';

export function multiply(a: number, b: number): number {
  return QrScanner.multiply(a, b);
}

export async function scan(): Promise<string> {
  return await QrScanner.scan();
}
