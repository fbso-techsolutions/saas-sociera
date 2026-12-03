import { describe, expect, it } from 'vitest';
import { renderToString } from 'react-dom/server';
import App from './App';

describe('App', () => {
  it('renderiza o nome da Sociera', () => {
    const html = renderToString(<App />);
    expect(html).toContain('Sociera');
  });
});
