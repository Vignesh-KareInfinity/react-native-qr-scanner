import { useState } from 'react';
import { Text, View, StyleSheet, TouchableOpacity } from 'react-native';
import { multiply, scan } from 'react-native-qr-scanner';

const result = multiply(3, 7);

export default function App() {
  const [barcode, setBarcode] = useState('');
  const scanBarcode = async () => {
    let scanned = await scan();
    console.log(scanned);
    setBarcode(barcode);
  };
  return (
    <View style={styles.container}>
      <Text>Result: {result}</Text>
      <TouchableOpacity onPress={scanBarcode}>
        <Text>Scan: {barcode}</Text>
      </TouchableOpacity>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});
