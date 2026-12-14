"""Process entry of the payments API."""
import uvicorn


def main():
    uvicorn.run('payments.api:router', host='0.0.0.0', port=8000)


if __name__ == '__main__':
    main()
