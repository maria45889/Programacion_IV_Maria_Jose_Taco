// app/index.tsx — función Paso1 (Consultorio Veterinario Huellitas)
import { ScrollView, StyleSheet, Text, View } from 'react-native'

export function Paso1Consultorio() {
  return (
    <ScrollView style={estilosPaso1.pantalla} contentContainerStyle={{ gap: 24, padding: 16 }}>

      {/* ── Columna: Equipo del consultorio ─────────────────────── */}
      <Text style={estilosPaso1.etiqueta}>flexDirection: 'column' (Equipo veterinario)</Text>
      <View style={estilosPaso1.columna}>
        <View style={[estilosPaso1.caja, { backgroundColor: '#0f766e' }]}>
          <Text style={estilosPaso1.textoCaja}>Dra. Carmen Ruiz</Text>
        </View>
        <View style={[estilosPaso1.caja, { backgroundColor: '#0d9488' }]}>
          <Text style={estilosPaso1.textoCaja}>Dr. Luis Mendoza</Text>
        </View>
        <View style={[estilosPaso1.caja, { backgroundColor: '#14b8a6' }]}>
          <Text style={estilosPaso1.textoCaja}>Téc. Ana Torres</Text>
        </View>
      </View>

      {/* ── Fila: Servicios del consultorio ─────────────────────── */}
      <Text style={estilosPaso1.etiqueta}>
        flexDirection: 'row' + justifyContent: 'space-between'
      </Text>
      <View style={estilosPaso1.fila}>
        <View style={[estilosPaso1.caja, { backgroundColor: '#0369a1' }]}>
          <Text style={estilosPaso1.textoCaja}>Consulta</Text>
        </View>
        <View style={[estilosPaso1.caja, { backgroundColor: '#0284c7' }]}>
          <Text style={estilosPaso1.textoCaja}>Vacunación</Text>
        </View>
        <View style={[estilosPaso1.caja, { backgroundColor: '#38bdf8' }]}>
          <Text style={estilosPaso1.textoCaja}>Baño</Text>
        </View>
      </View>

      {/* ── flex proporcional: Agenda del día ───────────────────── */}
      <Text style={estilosPaso1.etiqueta}>flex proporcional: Agenda 2 / 1 / 1</Text>
      <View style={estilosPaso1.filaFlex}>
        <View style={{ flex: 2, backgroundColor: '#7c2d12', padding: 8, borderRadius: 6 }}>
          <Text style={estilosPaso1.textoCaja}>Sala de espera (flex: 2)</Text>
        </View>
        <View style={{ flex: 1, backgroundColor: '#9a3412', padding: 8, borderRadius: 6 }}>
          <Text style={estilosPaso1.textoCaja}>Consultorio 1</Text>
        </View>
        <View style={{ flex: 1, backgroundColor: '#c2410c', padding: 8, borderRadius: 6 }}>
          <Text style={estilosPaso1.textoCaja}>Consultorio 2</Text>
        </View>
      </View>

      {/* ── flexWrap: Servicios adicionales ─────────────────────── */}
      <Text style={estilosPaso1.etiqueta}>flexWrap: 'wrap' + gap: 8 (Catálogo de servicios)</Text>
      <View style={estilosPaso1.rejilla}>
        {['Desparasitación', 'Cirugía menor', 'Ecografía', 'Dentista', 'Peluquería', 'Laboratorio'].map((nombre) => (
          <View key={nombre} style={estilosPaso1.chip}>
            <Text style={estilosPaso1.textoChip}>{nombre}</Text>
          </View>
        ))}
      </View>

    </ScrollView>
  )
}

const estilosPaso1 = StyleSheet.create({
  pantalla: { flex: 1, backgroundColor: '#f0fdfa' }, // Fondo claro de consultorio
  etiqueta: { fontSize: 12, color: '#0f766e', fontFamily: 'monospace', fontWeight: 'bold' }, // Verde azulado veterinario
  columna: {
    flexDirection: 'column',
    gap: 8,
  },
  fila: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  filaFlex: {
    flexDirection: 'row',
    gap: 6,
  },
  caja: {
    padding: 12,
    borderRadius: 8,
    alignItems: 'center',
  },
  textoCaja: { color: '#ffffff', fontWeight: '700', fontSize: 13 },
  rejilla: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    gap: 8,
  },
  chip: {
    backgroundColor: '#0f766e', // Verde azulado veterinario
    paddingVertical: 6,
    paddingHorizontal: 12,
    borderRadius: 999,
  },
  textoChip: { color: '#ffffff', fontSize: 13, fontWeight: '600' },
})
